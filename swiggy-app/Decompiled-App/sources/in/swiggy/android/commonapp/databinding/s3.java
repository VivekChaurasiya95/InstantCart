package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.google.android.material.appbar.AppBarLayout;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class s3 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final SwiggyCommonRecyclerView A;
    public final FrameLayout B;
    public final View C;
    public final androidx.compose.runtime.internal.b D;
    public final SearchBarItem E;
    public final FrameLayout F;
    public final a6 G;
    public final SwiggySwipeRefreshLayout H;
    public final l4 I;
    public in.swiggy.android.discovery.pageviewmodels.k J;
    public in.swiggy.android.discovery.usecases.o0 K;
    public final FrameLayout L;
    public final FrameLayout M;
    public com.example.widget_inline_filters.databinding.b N;
    public long O;
    public final x0 w;
    public final w x;
    public final CoordinatorLayout y;
    public final AppBarLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(16);
        P = zVar;
        zVar.Q(2, new String[]{"item_toolbar_with_title_and_image_support"}, new int[]{12}, new int[]{in.swiggy.android.commonapp.i.item_toolbar_with_title_and_image_support});
        zVar.Q(7, new String[]{"discovery_facet_bar", "collection_activity_toolbar_shimmer_layout"}, new int[]{13, 14}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar, in.swiggy.android.commonapp.i.collection_activity_toolbar_shimmer_layout});
        zVar.Q(11, new String[]{"quicks_shimmer_layout"}, new int[]{15}, new int[]{in.swiggy.android.commonapp.i.quicks_shimmer_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_discovery_error_layout, 10);
    }

    public s3(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 16, P, Q);
        x0 x0Var = (x0) objArrX[13];
        w wVar = (w) objArrX[14];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[6];
        FrameLayout frameLayout = (FrameLayout) objArrX[7];
        View view2 = (View) objArrX[8];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[10]);
        SearchBarItem searchBarItem = (SearchBarItem) objArrX[3];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[11];
        a6 a6Var = (a6) objArrX[15];
        SwiggySwipeRefreshLayout swiggySwipeRefreshLayout = (SwiggySwipeRefreshLayout) objArrX[5];
        l4 l4Var = (l4) objArrX[12];
        super(26, view, gVar);
        this.w = x0Var;
        this.x = wVar;
        this.y = coordinatorLayout;
        this.z = appBarLayout;
        this.A = swiggyCommonRecyclerView;
        this.B = frameLayout;
        this.C = view2;
        this.D = bVar;
        this.E = searchBarItem;
        this.F = frameLayout2;
        this.G = a6Var;
        this.H = swiggySwipeRefreshLayout;
        this.I = l4Var;
        this.O = -1L;
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        if (wVar != null) {
            wVar.f10148k = this;
        }
        coordinatorLayout.setTag(null);
        appBarLayout.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        frameLayout.setTag(null);
        view2.setTag(null);
        bVar.f6555e = this;
        ((LinearLayout) objArrX[2]).setTag(null);
        FrameLayout frameLayout3 = (FrameLayout) objArrX[4];
        this.L = frameLayout3;
        frameLayout3.setTag(null);
        FrameLayout frameLayout4 = (FrameLayout) objArrX[9];
        this.M = frameLayout4;
        frameLayout4.setTag(null);
        searchBarItem.setTag(null);
        frameLayout2.setTag(null);
        if (a6Var != null) {
            a6Var.f10148k = this;
        }
        swiggySwipeRefreshLayout.setTag(null);
        if (l4Var != null) {
            l4Var.f10148k = this;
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
                    this.O |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 33554432;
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
        this.w.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 == i2) {
            this.J = (in.swiggy.android.discovery.pageviewmodels.k) obj;
            synchronized (this) {
                this.O |= 67108864;
            }
            c(225);
            C();
            return true;
        }
        if (117 != i2) {
            return false;
        }
        this.K = (in.swiggy.android.discovery.usecases.o0) obj;
        synchronized (this) {
            this.O |= 134217728;
        }
        c(117);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0190  */
    /* JADX WARN: Code duplicated, block: B:104:0x019a  */
    /* JADX WARN: Code duplicated, block: B:105:0x019d  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:110:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:114:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:117:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:130:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:136:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:137:0x0202  */
    /* JADX WARN: Code duplicated, block: B:140:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x0214  */
    /* JADX WARN: Code duplicated, block: B:142:0x0217  */
    /* JADX WARN: Code duplicated, block: B:145:0x0220  */
    /* JADX WARN: Code duplicated, block: B:146:0x0227  */
    /* JADX WARN: Code duplicated, block: B:149:0x022f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:150:0x0231  */
    /* JADX WARN: Code duplicated, block: B:152:0x0236  */
    /* JADX WARN: Code duplicated, block: B:155:0x0240  */
    /* JADX WARN: Code duplicated, block: B:156:0x0250  */
    /* JADX WARN: Code duplicated, block: B:158:0x025b  */
    /* JADX WARN: Code duplicated, block: B:161:0x026f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:162:0x0271  */
    /* JADX WARN: Code duplicated, block: B:163:0x027c  */
    /* JADX WARN: Code duplicated, block: B:165:0x0286  */
    /* JADX WARN: Code duplicated, block: B:168:0x0290 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x0292  */
    /* JADX WARN: Code duplicated, block: B:171:0x0297  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:175:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:179:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:180:0x02af  */
    /* JADX WARN: Code duplicated, block: B:182:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:185:0x02be  */
    /* JADX WARN: Code duplicated, block: B:186:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:188:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0305 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:192:0x0307  */
    /* JADX WARN: Code duplicated, block: B:193:0x030a  */
    /* JADX WARN: Code duplicated, block: B:196:0x0313  */
    /* JADX WARN: Code duplicated, block: B:197:0x0316  */
    /* JADX WARN: Code duplicated, block: B:200:0x031d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:201:0x031f  */
    /* JADX WARN: Code duplicated, block: B:202:0x0322  */
    /* JADX WARN: Code duplicated, block: B:205:0x0352  */
    /* JADX WARN: Code duplicated, block: B:228:0x03e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:229:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:230:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:233:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:235:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:238:0x0402  */
    /* JADX WARN: Code duplicated, block: B:239:0x0405  */
    /* JADX WARN: Code duplicated, block: B:241:0x0408  */
    /* JADX WARN: Code duplicated, block: B:243:0x040d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0419 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x041b  */
    /* JADX WARN: Code duplicated, block: B:249:0x0420  */
    /* JADX WARN: Code duplicated, block: B:252:0x042a  */
    /* JADX WARN: Code duplicated, block: B:253:0x042d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0436 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x0438  */
    /* JADX WARN: Code duplicated, block: B:259:0x043b  */
    /* JADX WARN: Code duplicated, block: B:262:0x0444  */
    /* JADX WARN: Code duplicated, block: B:263:0x0450  */
    /* JADX WARN: Code duplicated, block: B:278:0x048b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x048d  */
    /* JADX WARN: Code duplicated, block: B:281:0x0492  */
    /* JADX WARN: Code duplicated, block: B:284:0x049a  */
    /* JADX WARN: Code duplicated, block: B:285:0x049d  */
    /* JADX WARN: Code duplicated, block: B:287:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:288:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:293:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:298:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:301:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:302:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:304:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:307:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:310:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:313:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:316:0x050b  */
    /* JADX WARN: Code duplicated, block: B:318:0x0512  */
    /* JADX WARN: Code duplicated, block: B:31:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:321:0x051c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0568  */
    /* JADX WARN: Code duplicated, block: B:327:0x0575  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:330:0x0582  */
    /* JADX WARN: Code duplicated, block: B:333:0x058f  */
    /* JADX WARN: Code duplicated, block: B:336:0x059e  */
    /* JADX WARN: Code duplicated, block: B:339:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:341:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:344:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:347:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:349:0x05da  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:350:0x05e6  */
    /* JADX WARN: Code duplicated, block: B:353:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:362:0x0625  */
    /* JADX WARN: Code duplicated, block: B:365:0x0632  */
    /* JADX WARN: Code duplicated, block: B:368:0x063d  */
    /* JADX WARN: Code duplicated, block: B:371:0x0648  */
    /* JADX WARN: Code duplicated, block: B:374:0x0653  */
    /* JADX WARN: Code duplicated, block: B:377:0x0660  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:380:0x0685  */
    /* JADX WARN: Code duplicated, block: B:387:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x0102  */
    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    /* JADX WARN: Code duplicated, block: B:65:0x0109  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:71:0x0118  */
    /* JADX WARN: Code duplicated, block: B:74:0x0121  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:80:0x013e  */
    /* JADX WARN: Code duplicated, block: B:83:0x014b  */
    /* JADX WARN: Code duplicated, block: B:85:0x014f  */
    /* JADX WARN: Code duplicated, block: B:87:0x015f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0170  */
    /* JADX WARN: Code duplicated, block: B:91:0x0173  */
    /* JADX WARN: Code duplicated, block: B:93:0x0176  */
    /* JADX WARN: Code duplicated, block: B:95:0x017b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0189 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:99:0x018b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r98v0, types: [androidx.databinding.z, in.swiggy.android.commonapp.databinding.s3] */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        in.swiggy.android.feature.search.facets.u uVar;
        in.swiggy.android.discovery.viewmodels.o oVar;
        in.swiggy.android.discovery.usecases.y1 y1Var;
        in.swiggy.android.discovery.viewmodels.e eVar;
        in.swiggy.android.discovery.usecases.m0 m0Var;
        androidx.recyclerview.widget.u uVar2;
        in.swiggy.dls.componentkit.searchbar.a aVar;
        ?? r11;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        in.swiggy.android.discovery.usecases.u uVar3;
        in.swiggy.android.mxn.grid.helpers.f fVar;
        ObservableArrayList observableArrayList;
        in.swiggy.android.viewmodelfactoryutils.f fVar2;
        long j7;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        boolean z5;
        int i5;
        int i6;
        boolean z6;
        boolean z7;
        HashMap map;
        in.swiggy.android.discovery.viewmodels.o oVar2;
        int i7;
        in.swiggy.android.discovery.usecases.c0 c0Var;
        boolean z8;
        boolean z9;
        boolean z10;
        int i8;
        int i9;
        in.swiggy.android.discovery.usecases.c0 c0Var2;
        boolean z11;
        boolean z12;
        long j8;
        long j9;
        androidx.databinding.z zVar;
        boolean z13;
        AppBarLayout appBarLayout;
        ObservableInt observableInt;
        int i10;
        in.swiggy.android.discovery.usecases.c0 c0Var3;
        boolean z14;
        boolean z15;
        int i11;
        int i12;
        int i13;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        in.swiggy.android.clusterwidget.usecase.a aVar2;
        ObservableInt observableInt2;
        ObservableInt observableInt3;
        Object obj;
        in.swiggy.android.discovery.viewmodels.e eVar2;
        in.swiggy.android.discovery.usecases.m0 m0Var2;
        HashMap mapJ4;
        in.swiggy.android.discovery.viewmodels.o oVar3;
        in.swiggy.android.discovery.usecases.u uVar4;
        in.swiggy.android.feature.search.facets.u uVar5;
        in.swiggy.android.viewmodelfactoryutils.f fVar3;
        boolean z16;
        boolean z17;
        int i14;
        int i15;
        boolean z18;
        int i16;
        int i17;
        boolean z19;
        boolean z20;
        in.swiggy.android.discovery.usecases.y1 y1Var2;
        long j10;
        int i18;
        ObservableArrayList observableArrayList2;
        ObservableInt observableInt4;
        boolean z21;
        long j11;
        in.swiggy.android.discovery.viewmodels.o oVar4;
        in.swiggy.android.discovery.usecases.u uVar6;
        int i19;
        long j12;
        in.swiggy.android.discovery.usecases.y1 y1Var3;
        in.swiggy.android.feature.search.facets.u uVar7;
        long j13;
        in.swiggy.android.viewmodelfactoryutils.f fVarM4;
        boolean z22;
        ObservableInt observableInt5;
        ObservableBoolean observableBoolean3;
        in.swiggy.android.discovery.usecases.k1 k1VarO4;
        in.swiggy.android.discovery.usecases.y1 y1Var4;
        long j14;
        boolean z23;
        long j15;
        in.swiggy.android.feature.search.facets.u uVar8;
        ObservableField observableField;
        ObservableField observableField2;
        ObservableBoolean observableBoolean4;
        boolean z24;
        ObservableBoolean observableBoolean5;
        ObservableInt observableInt6;
        ObservableInt observableInt7;
        ObservableInt observableInt8;
        ObservableBoolean observableBoolean6;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        dagger.a aVar3;
        synchronized (this) {
            j2 = this.O;
            this.O = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.J;
        in.swiggy.android.discovery.usecases.o0 o0Var = this.K;
        if ((399874006 & j2) != 0) {
            long j16 = j2 & 335544320;
            j3 = 339738624;
            if (j16 != 0) {
                if (kVar != null) {
                    uVar2 = new androidx.recyclerview.widget.u(kVar, 5);
                    aVar3 = kVar.g1;
                    if (aVar3 == null) {
                        Intrinsics.l("reorderSearchBarHandler");
                        throw null;
                    }
                } else {
                    uVar2 = null;
                    aVar3 = null;
                }
                in.swiggy.android.discovery.reorder.n nVar = aVar3 != null ? (in.swiggy.android.discovery.reorder.n) aVar3.get() : null;
                j4 = 335806464;
                if (nVar != null) {
                    com.example.widget_inline_filters.databinding.b bVar = this.N;
                    com.example.widget_inline_filters.databinding.b bVar2 = bVar;
                    if (bVar == null) {
                        com.example.widget_inline_filters.databinding.b bVar3 = new com.example.widget_inline_filters.databinding.b(8);
                        this.N = bVar3;
                        bVar2 = bVar3;
                    }
                    bVar2.b = nVar;
                    aVar = (in.swiggy.dls.componentkit.searchbar.a) nVar.f42344h.getF87262a();
                    obj = bVar2;
                } else {
                    aVar = null;
                }
                if ((j2 & 335577088) != 0) {
                    if (kVar != null) {
                        observableBoolean8 = kVar.m2;
                    } else {
                        observableBoolean8 = null;
                    }
                    j5 = 369098752;
                    R(15, observableBoolean8);
                    boolean z25 = observableBoolean8 != null ? observableBoolean8.b : false;
                    if ((395384790 & j2) != 0) {
                        if (kVar != null) {
                            o0VarT4 = kVar.t4();
                        } else {
                            o0VarT4 = null;
                        }
                        if ((j2 & 335544322) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean7 = o0VarT4.E2;
                                j6 = 336592896;
                                fVar = o0VarT4.l4;
                            } else {
                                j6 = 336592896;
                                observableBoolean7 = null;
                                fVar = null;
                            }
                            R(1, observableBoolean7);
                            z17 = observableBoolean7 != null ? observableBoolean7.b : false;
                            if ((j2 & 335544324) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean6 = o0VarT4.A3;
                                } else {
                                    observableBoolean6 = null;
                                }
                                R(2, observableBoolean6);
                                if (observableBoolean6 != null) {
                                    z21 = observableBoolean6.b;
                                } else {
                                    z21 = false;
                                }
                                z16 = !z21;
                            } else {
                                z21 = false;
                                z16 = false;
                            }
                            if ((j2 & 335544336) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt8 = o0VarT4.D4;
                                } else {
                                    observableInt8 = null;
                                }
                                j11 = j2;
                                R(4, observableInt8);
                                i15 = observableInt8 != null ? observableInt8.b : 0;
                                if (j16 != 0 || o0VarT4 == null) {
                                    oVar4 = null;
                                    uVar6 = null;
                                    m0Var2 = null;
                                    mapJ4 = null;
                                } else {
                                    uVar6 = o0VarT4.m3;
                                    m0Var2 = o0VarT4.S4;
                                    mapJ4 = o0VarT4.J4();
                                    oVar4 = (in.swiggy.android.discovery.viewmodels.o) o0VarT4.Q2.getF87262a();
                                }
                                if ((j11 & 335609920) != 0) {
                                    oVar3 = oVar4;
                                    if (o0VarT4 != null) {
                                        ObservableInt observableInt9 = o0VarT4.G4;
                                        in.swiggy.android.discovery.usecases.u uVar9 = uVar6;
                                        observableInt7 = o0VarT4.B4;
                                        observableInt6 = observableInt9;
                                        uVar4 = uVar9;
                                    } else {
                                        uVar4 = uVar6;
                                        observableInt6 = null;
                                        observableInt7 = null;
                                    }
                                    z18 = z21;
                                    R(6, observableInt6);
                                    R(16, observableInt7);
                                    if (observableInt6 != null) {
                                        i19 = observableInt6.b;
                                    } else {
                                        i19 = 0;
                                    }
                                    i17 = observableInt7 != null ? observableInt7.b : 0;
                                    if ((j11 & 335544832) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean5 = o0VarT4.j3;
                                        } else {
                                            observableBoolean5 = null;
                                        }
                                        i16 = i19;
                                        R(9, observableBoolean5);
                                        z3 = observableBoolean5 != null ? observableBoolean5.b : false;
                                        if ((j11 & 360711552) != 0) {
                                            if (o0VarT4 != null) {
                                                k1VarO4 = o0VarT4.o4();
                                            } else {
                                                k1VarO4 = null;
                                            }
                                            if (k1VarO4 != null) {
                                                y1Var4 = k1VarO4.C;
                                            } else {
                                                y1Var4 = null;
                                            }
                                            if ((j11 & 335545728) != 0) {
                                                if (y1Var4 != null) {
                                                    observableBoolean4 = y1Var4.n;
                                                } else {
                                                    observableBoolean4 = null;
                                                }
                                                R(10, observableBoolean4);
                                                if (observableBoolean4 != null) {
                                                    z24 = observableBoolean4.b;
                                                } else {
                                                    z24 = false;
                                                }
                                                if ((j11 & 335545600) != 0) {
                                                    if (z24) {
                                                        j11 |= FileUtils.ONE_GB;
                                                    } else {
                                                        j11 |= 536870912;
                                                    }
                                                }
                                                if ((j11 & 335545472) != 0) {
                                                    if (z24) {
                                                        j11 |= 4294967296L;
                                                    } else {
                                                        j11 |= 2147483648L;
                                                    }
                                                }
                                                long j17 = j11;
                                                z23 = z24;
                                                j14 = j17;
                                            } else {
                                                j14 = j11;
                                                z23 = false;
                                            }
                                            j15 = j14;
                                            if ((j14 & 343932928) == 0) {
                                                uVar8 = null;
                                            } else {
                                                if (y1Var4 != null) {
                                                    observableField2 = y1Var4.f43030j;
                                                } else {
                                                    observableField2 = null;
                                                }
                                                R(23, observableField2);
                                                if (observableField2 != null) {
                                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                                } else {
                                                    uVar8 = null;
                                                }
                                            }
                                            if ((j15 & 352321536) != 0) {
                                                if (y1Var4 != null) {
                                                    observableField = y1Var4.f43029i;
                                                } else {
                                                    observableField = null;
                                                }
                                                uVar7 = uVar8;
                                                R(24, observableField);
                                                if (observableField != null) {
                                                    in.swiggy.android.discovery.usecases.y1 y1Var5 = y1Var4;
                                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                    j12 = j15;
                                                    z19 = z23;
                                                    y1Var3 = y1Var5;
                                                }
                                            } else {
                                                uVar7 = uVar8;
                                            }
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var4;
                                            eVar2 = null;
                                        } else {
                                            z3 = z3;
                                            i17 = i17;
                                            eVar2 = null;
                                            j12 = j11;
                                            z19 = false;
                                            y1Var3 = null;
                                            uVar7 = null;
                                        }
                                        if ((j12 & 335548416) != 0) {
                                            if (o0VarT4 != null) {
                                                long j18 = j12;
                                                fVarM4 = o0VarT4.m4();
                                                j13 = j18;
                                            } else {
                                                j13 = j12;
                                                fVarM4 = null;
                                            }
                                            R(12, fVarM4);
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        if ((j13 & j6) != 0) {
                                            if (o0VarT4 != null) {
                                                observableBoolean3 = o0VarT4.W2;
                                            } else {
                                                observableBoolean3 = null;
                                            }
                                            fVar3 = fVarM4;
                                            R(20, observableBoolean3);
                                            z22 = observableBoolean3 != null ? observableBoolean3.b : false;
                                            if ((j13 & j5) != 0) {
                                                if (o0VarT4 != null) {
                                                    observableInt5 = o0VarT4.C4;
                                                } else {
                                                    observableInt5 = null;
                                                }
                                                z20 = z22;
                                                R(25, observableInt5);
                                                if (observableInt5 != null) {
                                                    in.swiggy.android.discovery.usecases.y1 y1Var6 = y1Var3;
                                                    i14 = observableInt5.b;
                                                    j2 = j13;
                                                    uVar5 = uVar7;
                                                    y1Var2 = y1Var6;
                                                }
                                            } else {
                                                z20 = z22;
                                            }
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var3;
                                            i14 = 0;
                                        } else {
                                            fVar3 = fVarM4;
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var7 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var7;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        i16 = i19;
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j19 = j11;
                                            z23 = z24;
                                            j14 = j19;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var8 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var8;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j110 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j110;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var9 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var9;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var10 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var10;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    oVar3 = oVar4;
                                    uVar4 = uVar6;
                                    z18 = z21;
                                    i19 = 0;
                                }
                                if ((j11 & 335544832) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean5 = o0VarT4.j3;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    i16 = i19;
                                    R(9, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j111 = j11;
                                            z23 = z24;
                                            j14 = j111;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var11 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var11;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j112 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j112;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var12 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var12;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var13 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var13;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    i16 = i19;
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j113 = j11;
                                        z23 = z24;
                                        j14 = j113;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var14 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var14;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j114 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j114;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var15 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var15;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var16 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var16;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                j11 = j2;
                            }
                            if (j16 != 0) {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            } else {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            }
                            if ((j11 & 335609920) != 0) {
                                oVar3 = oVar4;
                                if (o0VarT4 != null) {
                                    ObservableInt observableInt10 = o0VarT4.G4;
                                    in.swiggy.android.discovery.usecases.u uVar10 = uVar6;
                                    observableInt7 = o0VarT4.B4;
                                    observableInt6 = observableInt10;
                                    uVar4 = uVar10;
                                } else {
                                    uVar4 = uVar6;
                                    observableInt6 = null;
                                    observableInt7 = null;
                                }
                                z18 = z21;
                                R(6, observableInt6);
                                R(16, observableInt7);
                                if (observableInt6 != null) {
                                    i19 = observableInt6.b;
                                } else {
                                    i19 = 0;
                                }
                                if (observableInt7 != null) {
                                }
                                if ((j11 & 335544832) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean5 = o0VarT4.j3;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    i16 = i19;
                                    R(9, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j115 = j11;
                                            z23 = z24;
                                            j14 = j115;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var17 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var17;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j116 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j116;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var18 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var18;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var19 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var19;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    i16 = i19;
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j117 = j11;
                                        z23 = z24;
                                        j14 = j117;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var110 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var110;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j118 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j118;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var111;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var112 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var112;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                oVar3 = oVar4;
                                uVar4 = uVar6;
                                z18 = z21;
                                i19 = 0;
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j119 = j11;
                                        z23 = z24;
                                        j14 = j119;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var113 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var113;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1110 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1110;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var114 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var114;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var115 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var115;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111 = j11;
                                    z23 = z24;
                                    j14 = j1111;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var116 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var116;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1112 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1112;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var117 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var117;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var118 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var118;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            j6 = 336592896;
                            fVar = null;
                        }
                        if ((j2 & 335544324) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean6 = o0VarT4.A3;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(2, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z21 = observableBoolean6.b;
                            } else {
                                z21 = false;
                            }
                            z16 = !z21;
                        } else {
                            z21 = false;
                            z16 = false;
                        }
                        if ((j2 & 335544336) != 0) {
                            if (o0VarT4 != null) {
                                observableInt8 = o0VarT4.D4;
                            } else {
                                observableInt8 = null;
                            }
                            j11 = j2;
                            R(4, observableInt8);
                            if (observableInt8 != null) {
                            }
                            if (j16 != 0) {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            } else {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            }
                            if ((j11 & 335609920) != 0) {
                                oVar3 = oVar4;
                                if (o0VarT4 != null) {
                                    ObservableInt observableInt11 = o0VarT4.G4;
                                    in.swiggy.android.discovery.usecases.u uVar11 = uVar6;
                                    observableInt7 = o0VarT4.B4;
                                    observableInt6 = observableInt11;
                                    uVar4 = uVar11;
                                } else {
                                    uVar4 = uVar6;
                                    observableInt6 = null;
                                    observableInt7 = null;
                                }
                                z18 = z21;
                                R(6, observableInt6);
                                R(16, observableInt7);
                                if (observableInt6 != null) {
                                    i19 = observableInt6.b;
                                } else {
                                    i19 = 0;
                                }
                                if (observableInt7 != null) {
                                }
                                if ((j11 & 335544832) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean5 = o0VarT4.j3;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    i16 = i19;
                                    R(9, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j1113 = j11;
                                            z23 = z24;
                                            j14 = j1113;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var119 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var119;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j1114 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j1114;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var1110 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var1110;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1111;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    i16 = i19;
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j1115 = j11;
                                        z23 = z24;
                                        j14 = j1115;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1112 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var1112;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1116 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1116;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1113 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1113;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1114 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1114;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                oVar3 = oVar4;
                                uVar4 = uVar6;
                                z18 = z21;
                                i19 = 0;
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j1117 = j11;
                                        z23 = z24;
                                        j14 = j1117;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1115 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var1115;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1118 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1118;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1116 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1116;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1117 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1117;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1119 = j11;
                                    z23 = z24;
                                    j14 = j1119;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1118 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1118;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11110 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11110;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1119 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1119;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11110 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11110;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            j11 = j2;
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt12 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar12 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt12;
                                uVar4 = uVar12;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j11111 = j11;
                                        z23 = z24;
                                        j14 = j11111;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var11111;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j11112 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j11112;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11112 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var11112;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11113 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11113;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j11113 = j11;
                                    z23 = z24;
                                    j14 = j11113;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11114 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11114;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11114 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11114;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11115 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11115;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11116 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11116;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j11115 = j11;
                                    z23 = z24;
                                    j14 = j11115;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11117 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11117;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11116 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11116;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11118 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11118;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11119 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11119;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11117 = j11;
                                z23 = z24;
                                j14 = j11117;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111110 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111110;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11118 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11118;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111112 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111112;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j6 = 336592896;
                        eVar2 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                        o0VarT4 = null;
                        fVar = null;
                        oVar3 = null;
                        uVar4 = null;
                        uVar5 = null;
                        fVar3 = null;
                        z16 = false;
                        z17 = false;
                        i14 = 0;
                        i15 = 0;
                        z18 = false;
                        i16 = 0;
                        z3 = false;
                        i17 = 0;
                        z19 = false;
                        z20 = false;
                        y1Var2 = null;
                    }
                    j10 = j2;
                    if ((j2 & j4) == 0) {
                        i18 = 0;
                    } else {
                        if (kVar != null) {
                            observableInt4 = kVar.U3;
                        } else {
                            observableInt4 = null;
                        }
                        R(18, observableInt4);
                        if (observableInt4 != null) {
                            i18 = observableInt4.b;
                        } else {
                            i18 = 0;
                        }
                    }
                    if ((j10 & 339738624) != 0) {
                        if (kVar != null) {
                            observableArrayList2 = kVar.W1;
                        } else {
                            observableArrayList2 = null;
                        }
                        T(22, observableArrayList2);
                        observableArrayList = observableArrayList2;
                    } else {
                        observableArrayList = null;
                    }
                    y1Var = y1Var2;
                    z2 = z18;
                    i5 = i16;
                    i6 = i17;
                    z6 = z19;
                    uVar = uVar5;
                    fVar2 = fVar3;
                    z7 = z20;
                    j7 = j10;
                    map = mapJ4;
                    z4 = z25;
                    z5 = z17;
                    i4 = i14;
                    i3 = i15;
                    uVar3 = uVar4;
                    m0Var = m0Var2;
                    z = z16;
                    eVar = eVar2;
                    i2 = i18;
                    oVar = oVar3;
                    r11 = obj;
                } else {
                    j5 = 369098752;
                }
                if ((395384790 & j2) != 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    } else {
                        o0VarT4 = null;
                    }
                    if ((j2 & 335544322) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean7 = o0VarT4.E2;
                            j6 = 336592896;
                            fVar = o0VarT4.l4;
                        } else {
                            j6 = 336592896;
                            observableBoolean7 = null;
                            fVar = null;
                        }
                        R(1, observableBoolean7);
                        if (observableBoolean7 != null) {
                        }
                        if ((j2 & 335544324) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean6 = o0VarT4.A3;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(2, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z21 = observableBoolean6.b;
                            } else {
                                z21 = false;
                            }
                            z16 = !z21;
                        } else {
                            z21 = false;
                            z16 = false;
                        }
                        if ((j2 & 335544336) != 0) {
                            if (o0VarT4 != null) {
                                observableInt8 = o0VarT4.D4;
                            } else {
                                observableInt8 = null;
                            }
                            j11 = j2;
                            R(4, observableInt8);
                            if (observableInt8 != null) {
                            }
                            if (j16 != 0) {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            } else {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            }
                            if ((j11 & 335609920) != 0) {
                                oVar3 = oVar4;
                                if (o0VarT4 != null) {
                                    ObservableInt observableInt13 = o0VarT4.G4;
                                    in.swiggy.android.discovery.usecases.u uVar13 = uVar6;
                                    observableInt7 = o0VarT4.B4;
                                    observableInt6 = observableInt13;
                                    uVar4 = uVar13;
                                } else {
                                    uVar4 = uVar6;
                                    observableInt6 = null;
                                    observableInt7 = null;
                                }
                                z18 = z21;
                                R(6, observableInt6);
                                R(16, observableInt7);
                                if (observableInt6 != null) {
                                    i19 = observableInt6.b;
                                } else {
                                    i19 = 0;
                                }
                                if (observableInt7 != null) {
                                }
                                if ((j11 & 335544832) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean5 = o0VarT4.j3;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    i16 = i19;
                                    R(9, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j11119 = j11;
                                            z23 = z24;
                                            j14 = j11119;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var111113 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var111113;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j111110 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j111110;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var111114 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var111114;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111115 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var111115;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    i16 = i19;
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111111 = j11;
                                        z23 = z24;
                                        j14 = j111111;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111116 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var111116;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111112 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111112;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111117 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var111117;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111118 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111118;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                oVar3 = oVar4;
                                uVar4 = uVar6;
                                z18 = z21;
                                i19 = 0;
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111113 = j11;
                                        z23 = z24;
                                        j14 = j111113;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111119 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var111119;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111114 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111114;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111110 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1111110;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j111115 = j11;
                                    z23 = z24;
                                    j14 = j111115;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111112 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1111112;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j111116 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j111116;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111113 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111113;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111114 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111114;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            j11 = j2;
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt14 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar14 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt14;
                                uVar4 = uVar14;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111117 = j11;
                                        z23 = z24;
                                        j14 = j111117;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111115 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var1111115;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111118 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111118;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111116 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1111116;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111117 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111117;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j111119 = j11;
                                    z23 = z24;
                                    j14 = j111119;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111118 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1111118;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111110 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111110;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111119 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111119;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111110 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111110;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111 = j11;
                                    z23 = z24;
                                    j14 = j1111111;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11111111;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111112 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111112;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111112 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111112;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111113 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j1111113 = j11;
                                z23 = z24;
                                j14 = j1111113;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111114 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var11111114;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j1111114 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j1111114;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111115 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111115;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111116 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111116;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j6 = 336592896;
                        fVar = null;
                    }
                    if ((j2 & 335544324) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean6 = o0VarT4.A3;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(2, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z21 = observableBoolean6.b;
                        } else {
                            z21 = false;
                        }
                        z16 = !z21;
                    } else {
                        z21 = false;
                        z16 = false;
                    }
                    if ((j2 & 335544336) != 0) {
                        if (o0VarT4 != null) {
                            observableInt8 = o0VarT4.D4;
                        } else {
                            observableInt8 = null;
                        }
                        j11 = j2;
                        R(4, observableInt8);
                        if (observableInt8 != null) {
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt15 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar15 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt15;
                                uVar4 = uVar15;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j1111115 = j11;
                                        z23 = z24;
                                        j14 = j1111115;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111117 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var11111117;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1111116 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1111116;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111118 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var11111118;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111119 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111119;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111117 = j11;
                                    z23 = z24;
                                    j14 = j1111117;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111110 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111110;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111118 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111118;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111111;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111112 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111112;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111119 = j11;
                                    z23 = z24;
                                    j14 = j1111119;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111113 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111113;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111110 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111110;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111114 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111114;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111115 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111115;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111 = j11;
                                z23 = z24;
                                j14 = j11111111;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111116 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111111116;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111112 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111112;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111117 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111117;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111118 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111118;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j11 = j2;
                    }
                    if (j16 != 0) {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    } else {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    }
                    if ((j11 & 335609920) != 0) {
                        oVar3 = oVar4;
                        if (o0VarT4 != null) {
                            ObservableInt observableInt16 = o0VarT4.G4;
                            in.swiggy.android.discovery.usecases.u uVar16 = uVar6;
                            observableInt7 = o0VarT4.B4;
                            observableInt6 = observableInt16;
                            uVar4 = uVar16;
                        } else {
                            uVar4 = uVar6;
                            observableInt6 = null;
                            observableInt7 = null;
                        }
                        z18 = z21;
                        R(6, observableInt6);
                        R(16, observableInt7);
                        if (observableInt6 != null) {
                            i19 = observableInt6.b;
                        } else {
                            i19 = 0;
                        }
                        if (observableInt7 != null) {
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j11111113 = j11;
                                    z23 = z24;
                                    j14 = j11111113;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111119 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111119;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111114 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111114;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111110 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111110;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111115 = j11;
                                z23 = z24;
                                j14 = j11111115;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111112 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var1111111112;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111116 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111116;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111113 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111114 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111114;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        oVar3 = oVar4;
                        uVar4 = uVar6;
                        z18 = z21;
                        i19 = 0;
                    }
                    if ((j11 & 335544832) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean5 = o0VarT4.j3;
                        } else {
                            observableBoolean5 = null;
                        }
                        i16 = i19;
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111117 = j11;
                                z23 = z24;
                                j14 = j11111117;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111115 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var1111111115;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111118 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111118;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111116 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111116;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111117 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111117;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        i16 = i19;
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j11111119 = j11;
                            z23 = z24;
                            j14 = j11111119;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111118 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var1111111118;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j111111110 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j111111110;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111119 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111119;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var11111111110 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var11111111110;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    j6 = 336592896;
                    eVar2 = null;
                    m0Var2 = null;
                    mapJ4 = null;
                    o0VarT4 = null;
                    fVar = null;
                    oVar3 = null;
                    uVar4 = null;
                    uVar5 = null;
                    fVar3 = null;
                    z16 = false;
                    z17 = false;
                    i14 = 0;
                    i15 = 0;
                    z18 = false;
                    i16 = 0;
                    z3 = false;
                    i17 = 0;
                    z19 = false;
                    z20 = false;
                    y1Var2 = null;
                }
                j10 = j2;
                if ((j2 & j4) == 0) {
                    i18 = 0;
                } else {
                    if (kVar != null) {
                        observableInt4 = kVar.U3;
                    } else {
                        observableInt4 = null;
                    }
                    R(18, observableInt4);
                    if (observableInt4 != null) {
                        i18 = observableInt4.b;
                    } else {
                        i18 = 0;
                    }
                }
                if ((j10 & 339738624) != 0) {
                    if (kVar != null) {
                        observableArrayList2 = kVar.W1;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(22, observableArrayList2);
                    observableArrayList = observableArrayList2;
                } else {
                    observableArrayList = null;
                }
                y1Var = y1Var2;
                z2 = z18;
                i5 = i16;
                i6 = i17;
                z6 = z19;
                uVar = uVar5;
                fVar2 = fVar3;
                z7 = z20;
                j7 = j10;
                map = mapJ4;
                z4 = z25;
                z5 = z17;
                i4 = i14;
                i3 = i15;
                uVar3 = uVar4;
                m0Var = m0Var2;
                z = z16;
                eVar = eVar2;
                i2 = i18;
                oVar = oVar3;
                r11 = obj;
            } else {
                j4 = 335806464;
                uVar2 = null;
                aVar = null;
            }
            obj = aVar;
            if ((j2 & 335577088) != 0) {
                if (kVar != null) {
                    observableBoolean8 = kVar.m2;
                } else {
                    observableBoolean8 = null;
                }
                j5 = 369098752;
                R(15, observableBoolean8);
                if (observableBoolean8 != null) {
                }
                if ((395384790 & j2) != 0) {
                    if (kVar != null) {
                        o0VarT4 = kVar.t4();
                    } else {
                        o0VarT4 = null;
                    }
                    if ((j2 & 335544322) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean7 = o0VarT4.E2;
                            j6 = 336592896;
                            fVar = o0VarT4.l4;
                        } else {
                            j6 = 336592896;
                            observableBoolean7 = null;
                            fVar = null;
                        }
                        R(1, observableBoolean7);
                        if (observableBoolean7 != null) {
                        }
                        if ((j2 & 335544324) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean6 = o0VarT4.A3;
                            } else {
                                observableBoolean6 = null;
                            }
                            R(2, observableBoolean6);
                            if (observableBoolean6 != null) {
                                z21 = observableBoolean6.b;
                            } else {
                                z21 = false;
                            }
                            z16 = !z21;
                        } else {
                            z21 = false;
                            z16 = false;
                        }
                        if ((j2 & 335544336) != 0) {
                            if (o0VarT4 != null) {
                                observableInt8 = o0VarT4.D4;
                            } else {
                                observableInt8 = null;
                            }
                            j11 = j2;
                            R(4, observableInt8);
                            if (observableInt8 != null) {
                            }
                            if (j16 != 0) {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            } else {
                                oVar4 = null;
                                uVar6 = null;
                                m0Var2 = null;
                                mapJ4 = null;
                            }
                            if ((j11 & 335609920) != 0) {
                                oVar3 = oVar4;
                                if (o0VarT4 != null) {
                                    ObservableInt observableInt17 = o0VarT4.G4;
                                    in.swiggy.android.discovery.usecases.u uVar17 = uVar6;
                                    observableInt7 = o0VarT4.B4;
                                    observableInt6 = observableInt17;
                                    uVar4 = uVar17;
                                } else {
                                    uVar4 = uVar6;
                                    observableInt6 = null;
                                    observableInt7 = null;
                                }
                                z18 = z21;
                                R(6, observableInt6);
                                R(16, observableInt7);
                                if (observableInt6 != null) {
                                    i19 = observableInt6.b;
                                } else {
                                    i19 = 0;
                                }
                                if (observableInt7 != null) {
                                }
                                if ((j11 & 335544832) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean5 = o0VarT4.j3;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    i16 = i19;
                                    R(9, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                    }
                                    if ((j11 & 360711552) != 0) {
                                        if (o0VarT4 != null) {
                                            k1VarO4 = o0VarT4.o4();
                                        } else {
                                            k1VarO4 = null;
                                        }
                                        if (k1VarO4 != null) {
                                            y1Var4 = k1VarO4.C;
                                        } else {
                                            y1Var4 = null;
                                        }
                                        if ((j11 & 335545728) != 0) {
                                            if (y1Var4 != null) {
                                                observableBoolean4 = y1Var4.n;
                                            } else {
                                                observableBoolean4 = null;
                                            }
                                            R(10, observableBoolean4);
                                            if (observableBoolean4 != null) {
                                                z24 = observableBoolean4.b;
                                            } else {
                                                z24 = false;
                                            }
                                            if ((j11 & 335545600) != 0) {
                                                if (z24) {
                                                    j11 |= FileUtils.ONE_GB;
                                                } else {
                                                    j11 |= 536870912;
                                                }
                                            }
                                            if ((j11 & 335545472) != 0) {
                                                if (z24) {
                                                    j11 |= 4294967296L;
                                                } else {
                                                    j11 |= 2147483648L;
                                                }
                                            }
                                            long j111111111 = j11;
                                            z23 = z24;
                                            j14 = j111111111;
                                        } else {
                                            j14 = j11;
                                            z23 = false;
                                        }
                                        j15 = j14;
                                        if ((j14 & 343932928) == 0) {
                                            uVar8 = null;
                                        } else {
                                            if (y1Var4 != null) {
                                                observableField2 = y1Var4.f43030j;
                                            } else {
                                                observableField2 = null;
                                            }
                                            R(23, observableField2);
                                            if (observableField2 != null) {
                                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                            } else {
                                                uVar8 = null;
                                            }
                                        }
                                        if ((j15 & 352321536) != 0) {
                                            if (y1Var4 != null) {
                                                observableField = y1Var4.f43029i;
                                            } else {
                                                observableField = null;
                                            }
                                            uVar7 = uVar8;
                                            R(24, observableField);
                                            if (observableField != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111 = y1Var4;
                                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                                j12 = j15;
                                                z19 = z23;
                                                y1Var3 = y1Var11111111111;
                                            }
                                        } else {
                                            uVar7 = uVar8;
                                        }
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var4;
                                        eVar2 = null;
                                    } else {
                                        z3 = z3;
                                        i17 = i17;
                                        eVar2 = null;
                                        j12 = j11;
                                        z19 = false;
                                        y1Var3 = null;
                                        uVar7 = null;
                                    }
                                    if ((j12 & 335548416) != 0) {
                                        if (o0VarT4 != null) {
                                            long j111111112 = j12;
                                            fVarM4 = o0VarT4.m4();
                                            j13 = j111111112;
                                        } else {
                                            j13 = j12;
                                            fVarM4 = null;
                                        }
                                        R(12, fVarM4);
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    if ((j13 & j6) != 0) {
                                        if (o0VarT4 != null) {
                                            observableBoolean3 = o0VarT4.W2;
                                        } else {
                                            observableBoolean3 = null;
                                        }
                                        fVar3 = fVarM4;
                                        R(20, observableBoolean3);
                                        if (observableBoolean3 != null) {
                                        }
                                        if ((j13 & j5) != 0) {
                                            if (o0VarT4 != null) {
                                                observableInt5 = o0VarT4.C4;
                                            } else {
                                                observableInt5 = null;
                                            }
                                            z20 = z22;
                                            R(25, observableInt5);
                                            if (observableInt5 != null) {
                                                in.swiggy.android.discovery.usecases.y1 y1Var11111111112 = y1Var3;
                                                i14 = observableInt5.b;
                                                j2 = j13;
                                                uVar5 = uVar7;
                                                y1Var2 = y1Var11111111112;
                                            }
                                        } else {
                                            z20 = z22;
                                        }
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var3;
                                        i14 = 0;
                                    } else {
                                        fVar3 = fVarM4;
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111111113 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var11111111113;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    i16 = i19;
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111111113 = j11;
                                        z23 = z24;
                                        j14 = j111111113;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111111114 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var11111111114;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111111114 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111111114;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111111115 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var11111111115;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111116 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111111116;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                oVar3 = oVar4;
                                uVar4 = uVar6;
                                z18 = z21;
                                i19 = 0;
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111111115 = j11;
                                        z23 = z24;
                                        j14 = j111111115;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111111117 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var11111111117;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111111116 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111111116;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var11111111118 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var11111111118;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111119 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111111119;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j111111117 = j11;
                                    z23 = z24;
                                    j14 = j111111117;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111110 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111111110;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j111111118 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j111111118;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111111 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111111111;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111112 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111112;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            j11 = j2;
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt18 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar18 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt18;
                                uVar4 = uVar18;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111111119 = j11;
                                        z23 = z24;
                                        j14 = j111111119;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111111111113 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var111111111113;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1111111110 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1111111110;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111111111114 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var111111111114;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111115 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111111115;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111111 = j11;
                                    z23 = z24;
                                    j14 = j1111111111;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111116 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111111116;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111111112 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111111112;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111117 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111111117;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111118 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111118;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111113 = j11;
                                    z23 = z24;
                                    j14 = j1111111113;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111119 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111111119;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111111114 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111111114;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111110 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111110;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j1111111115 = j11;
                                z23 = z24;
                                j14 = j1111111115;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111112 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var1111111111112;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j1111111116 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j1111111116;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111113 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111114 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111111114;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j6 = 336592896;
                        fVar = null;
                    }
                    if ((j2 & 335544324) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean6 = o0VarT4.A3;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(2, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z21 = observableBoolean6.b;
                        } else {
                            z21 = false;
                        }
                        z16 = !z21;
                    } else {
                        z21 = false;
                        z16 = false;
                    }
                    if ((j2 & 335544336) != 0) {
                        if (o0VarT4 != null) {
                            observableInt8 = o0VarT4.D4;
                        } else {
                            observableInt8 = null;
                        }
                        j11 = j2;
                        R(4, observableInt8);
                        if (observableInt8 != null) {
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt19 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar19 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt19;
                                uVar4 = uVar19;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j1111111117 = j11;
                                        z23 = z24;
                                        j14 = j1111111117;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111111111115 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var1111111111115;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j1111111118 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j1111111118;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111111111116 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1111111111116;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111117 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111117;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111119 = j11;
                                    z23 = z24;
                                    j14 = j1111111119;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111118 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1111111111118;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111111110 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111111110;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111119 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111119;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111110 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111110;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j11111111111 = j11;
                                    z23 = z24;
                                    j14 = j11111111111;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111111 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11111111111111;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111111112 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111111112;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111112 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111111111112;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111113 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111113 = j11;
                                z23 = z24;
                                j14 = j11111111113;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111114 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var11111111111114;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111111114 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111111114;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111115 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111115;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111116 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111111111116;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j11 = j2;
                    }
                    if (j16 != 0) {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    } else {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    }
                    if ((j11 & 335609920) != 0) {
                        oVar3 = oVar4;
                        if (o0VarT4 != null) {
                            ObservableInt observableInt110 = o0VarT4.G4;
                            in.swiggy.android.discovery.usecases.u uVar110 = uVar6;
                            observableInt7 = o0VarT4.B4;
                            observableInt6 = observableInt110;
                            uVar4 = uVar110;
                        } else {
                            uVar4 = uVar6;
                            observableInt6 = null;
                            observableInt7 = null;
                        }
                        z18 = z21;
                        R(6, observableInt6);
                        R(16, observableInt7);
                        if (observableInt6 != null) {
                            i19 = observableInt6.b;
                        } else {
                            i19 = 0;
                        }
                        if (observableInt7 != null) {
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j11111111115 = j11;
                                    z23 = z24;
                                    j14 = j11111111115;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111117 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11111111111117;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111111116 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111111116;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111118 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111111111118;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111119 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111119;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111117 = j11;
                                z23 = z24;
                                j14 = j11111111117;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111110 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111111111111110;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111111118 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111111118;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111111 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111111111;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111112 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111111111112;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        oVar3 = oVar4;
                        uVar4 = uVar6;
                        z18 = z21;
                        i19 = 0;
                    }
                    if ((j11 & 335544832) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean5 = o0VarT4.j3;
                        } else {
                            observableBoolean5 = null;
                        }
                        i16 = i19;
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111119 = j11;
                                z23 = z24;
                                j14 = j11111111119;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111113 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111111111111113;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j111111111110 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j111111111110;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111114 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111111114;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111115 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111111111115;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        i16 = i19;
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j111111111111 = j11;
                            z23 = z24;
                            j14 = j111111111111;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111116 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var111111111111116;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j111111111112 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j111111111112;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111117 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111111111117;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var111111111111118 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var111111111111118;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    j6 = 336592896;
                    eVar2 = null;
                    m0Var2 = null;
                    mapJ4 = null;
                    o0VarT4 = null;
                    fVar = null;
                    oVar3 = null;
                    uVar4 = null;
                    uVar5 = null;
                    fVar3 = null;
                    z16 = false;
                    z17 = false;
                    i14 = 0;
                    i15 = 0;
                    z18 = false;
                    i16 = 0;
                    z3 = false;
                    i17 = 0;
                    z19 = false;
                    z20 = false;
                    y1Var2 = null;
                }
                j10 = j2;
                if ((j2 & j4) == 0) {
                    i18 = 0;
                } else {
                    if (kVar != null) {
                        observableInt4 = kVar.U3;
                    } else {
                        observableInt4 = null;
                    }
                    R(18, observableInt4);
                    if (observableInt4 != null) {
                        i18 = observableInt4.b;
                    } else {
                        i18 = 0;
                    }
                }
                if ((j10 & 339738624) != 0) {
                    if (kVar != null) {
                        observableArrayList2 = kVar.W1;
                    } else {
                        observableArrayList2 = null;
                    }
                    T(22, observableArrayList2);
                    observableArrayList = observableArrayList2;
                } else {
                    observableArrayList = null;
                }
                y1Var = y1Var2;
                z2 = z18;
                i5 = i16;
                i6 = i17;
                z6 = z19;
                uVar = uVar5;
                fVar2 = fVar3;
                z7 = z20;
                j7 = j10;
                map = mapJ4;
                z4 = z25;
                z5 = z17;
                i4 = i14;
                i3 = i15;
                uVar3 = uVar4;
                m0Var = m0Var2;
                z = z16;
                eVar = eVar2;
                i2 = i18;
                oVar = oVar3;
                r11 = obj;
            } else {
                j5 = 369098752;
            }
            if ((395384790 & j2) != 0) {
                if (kVar != null) {
                    o0VarT4 = kVar.t4();
                } else {
                    o0VarT4 = null;
                }
                if ((j2 & 335544322) != 0) {
                    if (o0VarT4 != null) {
                        observableBoolean7 = o0VarT4.E2;
                        j6 = 336592896;
                        fVar = o0VarT4.l4;
                    } else {
                        j6 = 336592896;
                        observableBoolean7 = null;
                        fVar = null;
                    }
                    R(1, observableBoolean7);
                    if (observableBoolean7 != null) {
                    }
                    if ((j2 & 335544324) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean6 = o0VarT4.A3;
                        } else {
                            observableBoolean6 = null;
                        }
                        R(2, observableBoolean6);
                        if (observableBoolean6 != null) {
                            z21 = observableBoolean6.b;
                        } else {
                            z21 = false;
                        }
                        z16 = !z21;
                    } else {
                        z21 = false;
                        z16 = false;
                    }
                    if ((j2 & 335544336) != 0) {
                        if (o0VarT4 != null) {
                            observableInt8 = o0VarT4.D4;
                        } else {
                            observableInt8 = null;
                        }
                        j11 = j2;
                        R(4, observableInt8);
                        if (observableInt8 != null) {
                        }
                        if (j16 != 0) {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        } else {
                            oVar4 = null;
                            uVar6 = null;
                            m0Var2 = null;
                            mapJ4 = null;
                        }
                        if ((j11 & 335609920) != 0) {
                            oVar3 = oVar4;
                            if (o0VarT4 != null) {
                                ObservableInt observableInt111 = o0VarT4.G4;
                                in.swiggy.android.discovery.usecases.u uVar111 = uVar6;
                                observableInt7 = o0VarT4.B4;
                                observableInt6 = observableInt111;
                                uVar4 = uVar111;
                            } else {
                                uVar4 = uVar6;
                                observableInt6 = null;
                                observableInt7 = null;
                            }
                            z18 = z21;
                            R(6, observableInt6);
                            R(16, observableInt7);
                            if (observableInt6 != null) {
                                i19 = observableInt6.b;
                            } else {
                                i19 = 0;
                            }
                            if (observableInt7 != null) {
                            }
                            if ((j11 & 335544832) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean5 = o0VarT4.j3;
                                } else {
                                    observableBoolean5 = null;
                                }
                                i16 = i19;
                                R(9, observableBoolean5);
                                if (observableBoolean5 != null) {
                                }
                                if ((j11 & 360711552) != 0) {
                                    if (o0VarT4 != null) {
                                        k1VarO4 = o0VarT4.o4();
                                    } else {
                                        k1VarO4 = null;
                                    }
                                    if (k1VarO4 != null) {
                                        y1Var4 = k1VarO4.C;
                                    } else {
                                        y1Var4 = null;
                                    }
                                    if ((j11 & 335545728) != 0) {
                                        if (y1Var4 != null) {
                                            observableBoolean4 = y1Var4.n;
                                        } else {
                                            observableBoolean4 = null;
                                        }
                                        R(10, observableBoolean4);
                                        if (observableBoolean4 != null) {
                                            z24 = observableBoolean4.b;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((j11 & 335545600) != 0) {
                                            if (z24) {
                                                j11 |= FileUtils.ONE_GB;
                                            } else {
                                                j11 |= 536870912;
                                            }
                                        }
                                        if ((j11 & 335545472) != 0) {
                                            if (z24) {
                                                j11 |= 4294967296L;
                                            } else {
                                                j11 |= 2147483648L;
                                            }
                                        }
                                        long j111111111113 = j11;
                                        z23 = z24;
                                        j14 = j111111111113;
                                    } else {
                                        j14 = j11;
                                        z23 = false;
                                    }
                                    j15 = j14;
                                    if ((j14 & 343932928) == 0) {
                                        uVar8 = null;
                                    } else {
                                        if (y1Var4 != null) {
                                            observableField2 = y1Var4.f43030j;
                                        } else {
                                            observableField2 = null;
                                        }
                                        R(23, observableField2);
                                        if (observableField2 != null) {
                                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                        } else {
                                            uVar8 = null;
                                        }
                                    }
                                    if ((j15 & 352321536) != 0) {
                                        if (y1Var4 != null) {
                                            observableField = y1Var4.f43029i;
                                        } else {
                                            observableField = null;
                                        }
                                        uVar7 = uVar8;
                                        R(24, observableField);
                                        if (observableField != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var111111111111119 = y1Var4;
                                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                            j12 = j15;
                                            z19 = z23;
                                            y1Var3 = y1Var111111111111119;
                                        }
                                    } else {
                                        uVar7 = uVar8;
                                    }
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var4;
                                    eVar2 = null;
                                } else {
                                    z3 = z3;
                                    i17 = i17;
                                    eVar2 = null;
                                    j12 = j11;
                                    z19 = false;
                                    y1Var3 = null;
                                    uVar7 = null;
                                }
                                if ((j12 & 335548416) != 0) {
                                    if (o0VarT4 != null) {
                                        long j111111111114 = j12;
                                        fVarM4 = o0VarT4.m4();
                                        j13 = j111111111114;
                                    } else {
                                        j13 = j12;
                                        fVarM4 = null;
                                    }
                                    R(12, fVarM4);
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                if ((j13 & j6) != 0) {
                                    if (o0VarT4 != null) {
                                        observableBoolean3 = o0VarT4.W2;
                                    } else {
                                        observableBoolean3 = null;
                                    }
                                    fVar3 = fVarM4;
                                    R(20, observableBoolean3);
                                    if (observableBoolean3 != null) {
                                    }
                                    if ((j13 & j5) != 0) {
                                        if (o0VarT4 != null) {
                                            observableInt5 = o0VarT4.C4;
                                        } else {
                                            observableInt5 = null;
                                        }
                                        z20 = z22;
                                        R(25, observableInt5);
                                        if (observableInt5 != null) {
                                            in.swiggy.android.discovery.usecases.y1 y1Var1111111111111110 = y1Var3;
                                            i14 = observableInt5.b;
                                            j2 = j13;
                                            uVar5 = uVar7;
                                            y1Var2 = y1Var1111111111111110;
                                        }
                                    } else {
                                        z20 = z22;
                                    }
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var3;
                                    i14 = 0;
                                } else {
                                    fVar3 = fVarM4;
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111111111;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                i16 = i19;
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j111111111115 = j11;
                                    z23 = z24;
                                    j14 = j111111111115;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111111112 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1111111111111112;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j111111111116 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j111111111116;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111111113 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111111113;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111114 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111114;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            oVar3 = oVar4;
                            uVar4 = uVar6;
                            z18 = z21;
                            i19 = 0;
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j111111111117 = j11;
                                    z23 = z24;
                                    j14 = j111111111117;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111111115 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var1111111111111115;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j111111111118 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j111111111118;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var1111111111111116 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var1111111111111116;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111117 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111117;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j111111111119 = j11;
                                z23 = z24;
                                j14 = j111111111119;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111118 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var1111111111111118;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j1111111111110 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j1111111111110;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111119 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111119;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111111110 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111111111111110;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        j11 = j2;
                    }
                    if (j16 != 0) {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    } else {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    }
                    if ((j11 & 335609920) != 0) {
                        oVar3 = oVar4;
                        if (o0VarT4 != null) {
                            ObservableInt observableInt112 = o0VarT4.G4;
                            in.swiggy.android.discovery.usecases.u uVar112 = uVar6;
                            observableInt7 = o0VarT4.B4;
                            observableInt6 = observableInt112;
                            uVar4 = uVar112;
                        } else {
                            uVar4 = uVar6;
                            observableInt6 = null;
                            observableInt7 = null;
                        }
                        z18 = z21;
                        R(6, observableInt6);
                        R(16, observableInt7);
                        if (observableInt6 != null) {
                            i19 = observableInt6.b;
                        } else {
                            i19 = 0;
                        }
                        if (observableInt7 != null) {
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111111111 = j11;
                                    z23 = z24;
                                    j14 = j1111111111111;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var11111111111111111;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j1111111111112 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j1111111111112;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111111112 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var11111111111111112;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111111113 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111111113;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j1111111111113 = j11;
                                z23 = z24;
                                j14 = j1111111111113;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111111114 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var11111111111111114;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j1111111111114 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j1111111111114;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111111115 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111111115;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111111116 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111111111111116;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        oVar3 = oVar4;
                        uVar4 = uVar6;
                        z18 = z21;
                        i19 = 0;
                    }
                    if ((j11 & 335544832) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean5 = o0VarT4.j3;
                        } else {
                            observableBoolean5 = null;
                        }
                        i16 = i19;
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j1111111111115 = j11;
                                z23 = z24;
                                j14 = j1111111111115;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111111117 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var11111111111111117;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j1111111111116 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j1111111111116;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var11111111111111118 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var11111111111111118;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111111119 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111111111111119;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        i16 = i19;
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j1111111111117 = j11;
                            z23 = z24;
                            j14 = j1111111111117;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111111110 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var111111111111111110;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j1111111111118 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j1111111111118;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111111111 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111111111111111;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var111111111111111112 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var111111111111111112;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    j6 = 336592896;
                    fVar = null;
                }
                if ((j2 & 335544324) != 0) {
                    if (o0VarT4 != null) {
                        observableBoolean6 = o0VarT4.A3;
                    } else {
                        observableBoolean6 = null;
                    }
                    R(2, observableBoolean6);
                    if (observableBoolean6 != null) {
                        z21 = observableBoolean6.b;
                    } else {
                        z21 = false;
                    }
                    z16 = !z21;
                } else {
                    z21 = false;
                    z16 = false;
                }
                if ((j2 & 335544336) != 0) {
                    if (o0VarT4 != null) {
                        observableInt8 = o0VarT4.D4;
                    } else {
                        observableInt8 = null;
                    }
                    j11 = j2;
                    R(4, observableInt8);
                    if (observableInt8 != null) {
                    }
                    if (j16 != 0) {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    } else {
                        oVar4 = null;
                        uVar6 = null;
                        m0Var2 = null;
                        mapJ4 = null;
                    }
                    if ((j11 & 335609920) != 0) {
                        oVar3 = oVar4;
                        if (o0VarT4 != null) {
                            ObservableInt observableInt113 = o0VarT4.G4;
                            in.swiggy.android.discovery.usecases.u uVar113 = uVar6;
                            observableInt7 = o0VarT4.B4;
                            observableInt6 = observableInt113;
                            uVar4 = uVar113;
                        } else {
                            uVar4 = uVar6;
                            observableInt6 = null;
                            observableInt7 = null;
                        }
                        z18 = z21;
                        R(6, observableInt6);
                        R(16, observableInt7);
                        if (observableInt6 != null) {
                            i19 = observableInt6.b;
                        } else {
                            i19 = 0;
                        }
                        if (observableInt7 != null) {
                        }
                        if ((j11 & 335544832) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean5 = o0VarT4.j3;
                            } else {
                                observableBoolean5 = null;
                            }
                            i16 = i19;
                            R(9, observableBoolean5);
                            if (observableBoolean5 != null) {
                            }
                            if ((j11 & 360711552) != 0) {
                                if (o0VarT4 != null) {
                                    k1VarO4 = o0VarT4.o4();
                                } else {
                                    k1VarO4 = null;
                                }
                                if (k1VarO4 != null) {
                                    y1Var4 = k1VarO4.C;
                                } else {
                                    y1Var4 = null;
                                }
                                if ((j11 & 335545728) != 0) {
                                    if (y1Var4 != null) {
                                        observableBoolean4 = y1Var4.n;
                                    } else {
                                        observableBoolean4 = null;
                                    }
                                    R(10, observableBoolean4);
                                    if (observableBoolean4 != null) {
                                        z24 = observableBoolean4.b;
                                    } else {
                                        z24 = false;
                                    }
                                    if ((j11 & 335545600) != 0) {
                                        if (z24) {
                                            j11 |= FileUtils.ONE_GB;
                                        } else {
                                            j11 |= 536870912;
                                        }
                                    }
                                    if ((j11 & 335545472) != 0) {
                                        if (z24) {
                                            j11 |= 4294967296L;
                                        } else {
                                            j11 |= 2147483648L;
                                        }
                                    }
                                    long j1111111111119 = j11;
                                    z23 = z24;
                                    j14 = j1111111111119;
                                } else {
                                    j14 = j11;
                                    z23 = false;
                                }
                                j15 = j14;
                                if ((j14 & 343932928) == 0) {
                                    uVar8 = null;
                                } else {
                                    if (y1Var4 != null) {
                                        observableField2 = y1Var4.f43030j;
                                    } else {
                                        observableField2 = null;
                                    }
                                    R(23, observableField2);
                                    if (observableField2 != null) {
                                        uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                    } else {
                                        uVar8 = null;
                                    }
                                }
                                if ((j15 & 352321536) != 0) {
                                    if (y1Var4 != null) {
                                        observableField = y1Var4.f43029i;
                                    } else {
                                        observableField = null;
                                    }
                                    uVar7 = uVar8;
                                    R(24, observableField);
                                    if (observableField != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111111111113 = y1Var4;
                                        eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                        j12 = j15;
                                        z19 = z23;
                                        y1Var3 = y1Var111111111111111113;
                                    }
                                } else {
                                    uVar7 = uVar8;
                                }
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var4;
                                eVar2 = null;
                            } else {
                                z3 = z3;
                                i17 = i17;
                                eVar2 = null;
                                j12 = j11;
                                z19 = false;
                                y1Var3 = null;
                                uVar7 = null;
                            }
                            if ((j12 & 335548416) != 0) {
                                if (o0VarT4 != null) {
                                    long j11111111111110 = j12;
                                    fVarM4 = o0VarT4.m4();
                                    j13 = j11111111111110;
                                } else {
                                    j13 = j12;
                                    fVarM4 = null;
                                }
                                R(12, fVarM4);
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            if ((j13 & j6) != 0) {
                                if (o0VarT4 != null) {
                                    observableBoolean3 = o0VarT4.W2;
                                } else {
                                    observableBoolean3 = null;
                                }
                                fVar3 = fVarM4;
                                R(20, observableBoolean3);
                                if (observableBoolean3 != null) {
                                }
                                if ((j13 & j5) != 0) {
                                    if (o0VarT4 != null) {
                                        observableInt5 = o0VarT4.C4;
                                    } else {
                                        observableInt5 = null;
                                    }
                                    z20 = z22;
                                    R(25, observableInt5);
                                    if (observableInt5 != null) {
                                        in.swiggy.android.discovery.usecases.y1 y1Var111111111111111114 = y1Var3;
                                        i14 = observableInt5.b;
                                        j2 = j13;
                                        uVar5 = uVar7;
                                        y1Var2 = y1Var111111111111111114;
                                    }
                                } else {
                                    z20 = z22;
                                }
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var3;
                                i14 = 0;
                            } else {
                                fVar3 = fVarM4;
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111111115 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111111111115;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            i16 = i19;
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111111111 = j11;
                                z23 = z24;
                                j14 = j11111111111111;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111111116 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111111111111111116;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111111111112 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111111111112;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111111117 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var111111111111111117;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var111111111111111118 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var111111111111111118;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        oVar3 = oVar4;
                        uVar4 = uVar6;
                        z18 = z21;
                        i19 = 0;
                    }
                    if ((j11 & 335544832) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean5 = o0VarT4.j3;
                        } else {
                            observableBoolean5 = null;
                        }
                        i16 = i19;
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111111113 = j11;
                                z23 = z24;
                                j14 = j11111111111113;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var111111111111111119 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var111111111111111119;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111111111114 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111111111114;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111110 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111111110;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111111 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111111111111111;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        i16 = i19;
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j11111111111115 = j11;
                            z23 = z24;
                            j14 = j11111111111115;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111112 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var1111111111111111112;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j11111111111116 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j11111111111116;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111113 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111111111111113;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111114 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var1111111111111111114;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    j11 = j2;
                }
                if (j16 != 0) {
                    oVar4 = null;
                    uVar6 = null;
                    m0Var2 = null;
                    mapJ4 = null;
                } else {
                    oVar4 = null;
                    uVar6 = null;
                    m0Var2 = null;
                    mapJ4 = null;
                }
                if ((j11 & 335609920) != 0) {
                    oVar3 = oVar4;
                    if (o0VarT4 != null) {
                        ObservableInt observableInt114 = o0VarT4.G4;
                        in.swiggy.android.discovery.usecases.u uVar114 = uVar6;
                        observableInt7 = o0VarT4.B4;
                        observableInt6 = observableInt114;
                        uVar4 = uVar114;
                    } else {
                        uVar4 = uVar6;
                        observableInt6 = null;
                        observableInt7 = null;
                    }
                    z18 = z21;
                    R(6, observableInt6);
                    R(16, observableInt7);
                    if (observableInt6 != null) {
                        i19 = observableInt6.b;
                    } else {
                        i19 = 0;
                    }
                    if (observableInt7 != null) {
                    }
                    if ((j11 & 335544832) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean5 = o0VarT4.j3;
                        } else {
                            observableBoolean5 = null;
                        }
                        i16 = i19;
                        R(9, observableBoolean5);
                        if (observableBoolean5 != null) {
                        }
                        if ((j11 & 360711552) != 0) {
                            if (o0VarT4 != null) {
                                k1VarO4 = o0VarT4.o4();
                            } else {
                                k1VarO4 = null;
                            }
                            if (k1VarO4 != null) {
                                y1Var4 = k1VarO4.C;
                            } else {
                                y1Var4 = null;
                            }
                            if ((j11 & 335545728) != 0) {
                                if (y1Var4 != null) {
                                    observableBoolean4 = y1Var4.n;
                                } else {
                                    observableBoolean4 = null;
                                }
                                R(10, observableBoolean4);
                                if (observableBoolean4 != null) {
                                    z24 = observableBoolean4.b;
                                } else {
                                    z24 = false;
                                }
                                if ((j11 & 335545600) != 0) {
                                    if (z24) {
                                        j11 |= FileUtils.ONE_GB;
                                    } else {
                                        j11 |= 536870912;
                                    }
                                }
                                if ((j11 & 335545472) != 0) {
                                    if (z24) {
                                        j11 |= 4294967296L;
                                    } else {
                                        j11 |= 2147483648L;
                                    }
                                }
                                long j11111111111117 = j11;
                                z23 = z24;
                                j14 = j11111111111117;
                            } else {
                                j14 = j11;
                                z23 = false;
                            }
                            j15 = j14;
                            if ((j14 & 343932928) == 0) {
                                uVar8 = null;
                            } else {
                                if (y1Var4 != null) {
                                    observableField2 = y1Var4.f43030j;
                                } else {
                                    observableField2 = null;
                                }
                                R(23, observableField2);
                                if (observableField2 != null) {
                                    uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                                } else {
                                    uVar8 = null;
                                }
                            }
                            if ((j15 & 352321536) != 0) {
                                if (y1Var4 != null) {
                                    observableField = y1Var4.f43029i;
                                } else {
                                    observableField = null;
                                }
                                uVar7 = uVar8;
                                R(24, observableField);
                                if (observableField != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111115 = y1Var4;
                                    eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                    j12 = j15;
                                    z19 = z23;
                                    y1Var3 = y1Var1111111111111111115;
                                }
                            } else {
                                uVar7 = uVar8;
                            }
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var4;
                            eVar2 = null;
                        } else {
                            z3 = z3;
                            i17 = i17;
                            eVar2 = null;
                            j12 = j11;
                            z19 = false;
                            y1Var3 = null;
                            uVar7 = null;
                        }
                        if ((j12 & 335548416) != 0) {
                            if (o0VarT4 != null) {
                                long j11111111111118 = j12;
                                fVarM4 = o0VarT4.m4();
                                j13 = j11111111111118;
                            } else {
                                j13 = j12;
                                fVarM4 = null;
                            }
                            R(12, fVarM4);
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        if ((j13 & j6) != 0) {
                            if (o0VarT4 != null) {
                                observableBoolean3 = o0VarT4.W2;
                            } else {
                                observableBoolean3 = null;
                            }
                            fVar3 = fVarM4;
                            R(20, observableBoolean3);
                            if (observableBoolean3 != null) {
                            }
                            if ((j13 & j5) != 0) {
                                if (o0VarT4 != null) {
                                    observableInt5 = o0VarT4.C4;
                                } else {
                                    observableInt5 = null;
                                }
                                z20 = z22;
                                R(25, observableInt5);
                                if (observableInt5 != null) {
                                    in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111116 = y1Var3;
                                    i14 = observableInt5.b;
                                    j2 = j13;
                                    uVar5 = uVar7;
                                    y1Var2 = y1Var1111111111111111116;
                                }
                            } else {
                                z20 = z22;
                            }
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var3;
                            i14 = 0;
                        } else {
                            fVar3 = fVarM4;
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111117 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111111111111117;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        i16 = i19;
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j11111111111119 = j11;
                            z23 = z24;
                            j14 = j11111111111119;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111118 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var1111111111111111118;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j111111111111110 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j111111111111110;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var1111111111111111119 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var1111111111111111119;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111110 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var11111111111111111110;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    oVar3 = oVar4;
                    uVar4 = uVar6;
                    z18 = z21;
                    i19 = 0;
                }
                if ((j11 & 335544832) != 0) {
                    if (o0VarT4 != null) {
                        observableBoolean5 = o0VarT4.j3;
                    } else {
                        observableBoolean5 = null;
                    }
                    i16 = i19;
                    R(9, observableBoolean5);
                    if (observableBoolean5 != null) {
                    }
                    if ((j11 & 360711552) != 0) {
                        if (o0VarT4 != null) {
                            k1VarO4 = o0VarT4.o4();
                        } else {
                            k1VarO4 = null;
                        }
                        if (k1VarO4 != null) {
                            y1Var4 = k1VarO4.C;
                        } else {
                            y1Var4 = null;
                        }
                        if ((j11 & 335545728) != 0) {
                            if (y1Var4 != null) {
                                observableBoolean4 = y1Var4.n;
                            } else {
                                observableBoolean4 = null;
                            }
                            R(10, observableBoolean4);
                            if (observableBoolean4 != null) {
                                z24 = observableBoolean4.b;
                            } else {
                                z24 = false;
                            }
                            if ((j11 & 335545600) != 0) {
                                if (z24) {
                                    j11 |= FileUtils.ONE_GB;
                                } else {
                                    j11 |= 536870912;
                                }
                            }
                            if ((j11 & 335545472) != 0) {
                                if (z24) {
                                    j11 |= 4294967296L;
                                } else {
                                    j11 |= 2147483648L;
                                }
                            }
                            long j111111111111111 = j11;
                            z23 = z24;
                            j14 = j111111111111111;
                        } else {
                            j14 = j11;
                            z23 = false;
                        }
                        j15 = j14;
                        if ((j14 & 343932928) == 0) {
                            uVar8 = null;
                        } else {
                            if (y1Var4 != null) {
                                observableField2 = y1Var4.f43030j;
                            } else {
                                observableField2 = null;
                            }
                            R(23, observableField2);
                            if (observableField2 != null) {
                                uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                            } else {
                                uVar8 = null;
                            }
                        }
                        if ((j15 & 352321536) != 0) {
                            if (y1Var4 != null) {
                                observableField = y1Var4.f43029i;
                            } else {
                                observableField = null;
                            }
                            uVar7 = uVar8;
                            R(24, observableField);
                            if (observableField != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111111 = y1Var4;
                                eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                                j12 = j15;
                                z19 = z23;
                                y1Var3 = y1Var11111111111111111111;
                            }
                        } else {
                            uVar7 = uVar8;
                        }
                        j12 = j15;
                        z19 = z23;
                        y1Var3 = y1Var4;
                        eVar2 = null;
                    } else {
                        z3 = z3;
                        i17 = i17;
                        eVar2 = null;
                        j12 = j11;
                        z19 = false;
                        y1Var3 = null;
                        uVar7 = null;
                    }
                    if ((j12 & 335548416) != 0) {
                        if (o0VarT4 != null) {
                            long j111111111111112 = j12;
                            fVarM4 = o0VarT4.m4();
                            j13 = j111111111111112;
                        } else {
                            j13 = j12;
                            fVarM4 = null;
                        }
                        R(12, fVarM4);
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    if ((j13 & j6) != 0) {
                        if (o0VarT4 != null) {
                            observableBoolean3 = o0VarT4.W2;
                        } else {
                            observableBoolean3 = null;
                        }
                        fVar3 = fVarM4;
                        R(20, observableBoolean3);
                        if (observableBoolean3 != null) {
                        }
                        if ((j13 & j5) != 0) {
                            if (o0VarT4 != null) {
                                observableInt5 = o0VarT4.C4;
                            } else {
                                observableInt5 = null;
                            }
                            z20 = z22;
                            R(25, observableInt5);
                            if (observableInt5 != null) {
                                in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111112 = y1Var3;
                                i14 = observableInt5.b;
                                j2 = j13;
                                uVar5 = uVar7;
                                y1Var2 = y1Var11111111111111111112;
                            }
                        } else {
                            z20 = z22;
                        }
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var3;
                        i14 = 0;
                    } else {
                        fVar3 = fVarM4;
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111113 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var11111111111111111113;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    i16 = i19;
                }
                if ((j11 & 360711552) != 0) {
                    if (o0VarT4 != null) {
                        k1VarO4 = o0VarT4.o4();
                    } else {
                        k1VarO4 = null;
                    }
                    if (k1VarO4 != null) {
                        y1Var4 = k1VarO4.C;
                    } else {
                        y1Var4 = null;
                    }
                    if ((j11 & 335545728) != 0) {
                        if (y1Var4 != null) {
                            observableBoolean4 = y1Var4.n;
                        } else {
                            observableBoolean4 = null;
                        }
                        R(10, observableBoolean4);
                        if (observableBoolean4 != null) {
                            z24 = observableBoolean4.b;
                        } else {
                            z24 = false;
                        }
                        if ((j11 & 335545600) != 0) {
                            if (z24) {
                                j11 |= FileUtils.ONE_GB;
                            } else {
                                j11 |= 536870912;
                            }
                        }
                        if ((j11 & 335545472) != 0) {
                            if (z24) {
                                j11 |= 4294967296L;
                            } else {
                                j11 |= 2147483648L;
                            }
                        }
                        long j111111111111113 = j11;
                        z23 = z24;
                        j14 = j111111111111113;
                    } else {
                        j14 = j11;
                        z23 = false;
                    }
                    j15 = j14;
                    if ((j14 & 343932928) == 0) {
                        uVar8 = null;
                    } else {
                        if (y1Var4 != null) {
                            observableField2 = y1Var4.f43030j;
                        } else {
                            observableField2 = null;
                        }
                        R(23, observableField2);
                        if (observableField2 != null) {
                            uVar8 = (in.swiggy.android.feature.search.facets.u) observableField2.e();
                        } else {
                            uVar8 = null;
                        }
                    }
                    if ((j15 & 352321536) != 0) {
                        if (y1Var4 != null) {
                            observableField = y1Var4.f43029i;
                        } else {
                            observableField = null;
                        }
                        uVar7 = uVar8;
                        R(24, observableField);
                        if (observableField != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111114 = y1Var4;
                            eVar2 = (in.swiggy.android.discovery.viewmodels.e) observableField.e();
                            j12 = j15;
                            z19 = z23;
                            y1Var3 = y1Var11111111111111111114;
                        }
                    } else {
                        uVar7 = uVar8;
                    }
                    j12 = j15;
                    z19 = z23;
                    y1Var3 = y1Var4;
                    eVar2 = null;
                } else {
                    z3 = z3;
                    i17 = i17;
                    eVar2 = null;
                    j12 = j11;
                    z19 = false;
                    y1Var3 = null;
                    uVar7 = null;
                }
                if ((j12 & 335548416) != 0) {
                    if (o0VarT4 != null) {
                        long j111111111111114 = j12;
                        fVarM4 = o0VarT4.m4();
                        j13 = j111111111111114;
                    } else {
                        j13 = j12;
                        fVarM4 = null;
                    }
                    R(12, fVarM4);
                } else {
                    j13 = j12;
                    fVarM4 = null;
                }
                if ((j13 & j6) != 0) {
                    if (o0VarT4 != null) {
                        observableBoolean3 = o0VarT4.W2;
                    } else {
                        observableBoolean3 = null;
                    }
                    fVar3 = fVarM4;
                    R(20, observableBoolean3);
                    if (observableBoolean3 != null) {
                    }
                    if ((j13 & j5) != 0) {
                        if (o0VarT4 != null) {
                            observableInt5 = o0VarT4.C4;
                        } else {
                            observableInt5 = null;
                        }
                        z20 = z22;
                        R(25, observableInt5);
                        if (observableInt5 != null) {
                            in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111115 = y1Var3;
                            i14 = observableInt5.b;
                            j2 = j13;
                            uVar5 = uVar7;
                            y1Var2 = y1Var11111111111111111115;
                        }
                    } else {
                        z20 = z22;
                    }
                    j2 = j13;
                    uVar5 = uVar7;
                    y1Var2 = y1Var3;
                    i14 = 0;
                } else {
                    fVar3 = fVarM4;
                }
                if ((j13 & j5) != 0) {
                    if (o0VarT4 != null) {
                        observableInt5 = o0VarT4.C4;
                    } else {
                        observableInt5 = null;
                    }
                    z20 = z22;
                    R(25, observableInt5);
                    if (observableInt5 != null) {
                        in.swiggy.android.discovery.usecases.y1 y1Var11111111111111111116 = y1Var3;
                        i14 = observableInt5.b;
                        j2 = j13;
                        uVar5 = uVar7;
                        y1Var2 = y1Var11111111111111111116;
                    }
                } else {
                    z20 = z22;
                }
                j2 = j13;
                uVar5 = uVar7;
                y1Var2 = y1Var3;
                i14 = 0;
            } else {
                j6 = 336592896;
                eVar2 = null;
                m0Var2 = null;
                mapJ4 = null;
                o0VarT4 = null;
                fVar = null;
                oVar3 = null;
                uVar4 = null;
                uVar5 = null;
                fVar3 = null;
                z16 = false;
                z17 = false;
                i14 = 0;
                i15 = 0;
                z18 = false;
                i16 = 0;
                z3 = false;
                i17 = 0;
                z19 = false;
                z20 = false;
                y1Var2 = null;
            }
            j10 = j2;
            if ((j2 & j4) == 0) {
                i18 = 0;
            } else {
                if (kVar != null) {
                    observableInt4 = kVar.U3;
                } else {
                    observableInt4 = null;
                }
                R(18, observableInt4);
                if (observableInt4 != null) {
                    i18 = observableInt4.b;
                } else {
                    i18 = 0;
                }
            }
            if ((j10 & 339738624) != 0) {
                if (kVar != null) {
                    observableArrayList2 = kVar.W1;
                } else {
                    observableArrayList2 = null;
                }
                T(22, observableArrayList2);
                observableArrayList = observableArrayList2;
            } else {
                observableArrayList = null;
            }
            y1Var = y1Var2;
            z2 = z18;
            i5 = i16;
            i6 = i17;
            z6 = z19;
            uVar = uVar5;
            fVar2 = fVar3;
            z7 = z20;
            j7 = j10;
            map = mapJ4;
            z4 = z25;
            z5 = z17;
            i4 = i14;
            i3 = i15;
            uVar3 = uVar4;
            m0Var = m0Var2;
            z = z16;
            eVar = eVar2;
            i2 = i18;
            oVar = oVar3;
            r11 = obj;
        } else {
            j3 = 339738624;
            j4 = 335806464;
            j5 = 369098752;
            j6 = 336592896;
            uVar = null;
            oVar = null;
            y1Var = null;
            eVar = null;
            m0Var = null;
            uVar2 = null;
            aVar = null;
            r11 = 0;
            o0VarT4 = null;
            uVar3 = null;
            fVar = null;
            observableArrayList = null;
            fVar2 = null;
            j7 = j2;
            i2 = 0;
            z = false;
            i3 = 0;
            z2 = false;
            z3 = false;
            z4 = false;
            i4 = 0;
            z5 = false;
            i5 = 0;
            i6 = 0;
            z6 = false;
            z7 = false;
            map = null;
        }
        if ((j7 & 405407752) != 0) {
            in.swiggy.android.discovery.usecases.c0 c0Var4 = ((j7 & 402653184) == 0 || o0Var == null) ? null : new in.swiggy.android.discovery.usecases.c0(o0Var);
            if ((j7 & 402653192) != 0) {
                c0Var3 = c0Var4;
                ObservableBoolean observableBoolean9 = o0Var != null ? o0Var.s3 : null;
                i7 = i2;
                R(3, observableBoolean9);
                z14 = observableBoolean9 != null ? observableBoolean9.b : false;
                if ((j7 & 403308544) != 0) {
                    if (o0Var != null) {
                        aVar2 = o0Var.f42917m;
                    } else {
                        aVar2 = null;
                    }
                    z15 = z14;
                    if (aVar2 != null) {
                        observableInt2 = aVar2.b;
                        observableInt3 = aVar2.f31291a;
                    } else {
                        observableInt2 = null;
                        observableInt3 = null;
                    }
                    oVar2 = oVar;
                    R(17, observableInt2);
                    R(19, observableInt3);
                    if (observableInt2 != null) {
                        i11 = observableInt2.b;
                    } else {
                        i11 = 0;
                    }
                    i12 = observableInt3 != null ? observableInt3.b : 0;
                    if ((j7 & 402655232) != 0) {
                        if (o0Var != null) {
                            observableBoolean2 = o0Var.n3;
                        } else {
                            observableBoolean2 = null;
                        }
                        i13 = i11;
                        R(11, observableBoolean2);
                        z8 = observableBoolean2 != null ? observableBoolean2.b : false;
                        if ((j7 & 404750336) == 0) {
                            i9 = i12;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                            z9 = false;
                        } else {
                            if (o0Var != null) {
                                observableBoolean = o0Var.p3;
                            } else {
                                observableBoolean = null;
                            }
                            R(21, observableBoolean);
                            if (observableBoolean != null) {
                                i9 = i12;
                                z9 = observableBoolean.b;
                                c0Var = c0Var3;
                                z10 = z15;
                                i8 = i13;
                            } else {
                                i9 = i12;
                                c0Var = c0Var3;
                                z10 = z15;
                                i8 = i13;
                                z9 = false;
                            }
                        }
                    } else {
                        i13 = i11;
                    }
                    if ((j7 & 404750336) == 0) {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    } else {
                        if (o0Var != null) {
                            observableBoolean = o0Var.p3;
                        } else {
                            observableBoolean = null;
                        }
                        R(21, observableBoolean);
                        if (observableBoolean != null) {
                            i9 = i12;
                            z9 = observableBoolean.b;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                        } else {
                            i9 = i12;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                            z9 = false;
                        }
                    }
                } else {
                    oVar2 = oVar;
                    z15 = z14;
                    i11 = 0;
                }
                if ((j7 & 402655232) != 0) {
                    if (o0Var != null) {
                        observableBoolean2 = o0Var.n3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i13 = i11;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j7 & 404750336) == 0) {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    } else {
                        if (o0Var != null) {
                            observableBoolean = o0Var.p3;
                        } else {
                            observableBoolean = null;
                        }
                        R(21, observableBoolean);
                        if (observableBoolean != null) {
                            i9 = i12;
                            z9 = observableBoolean.b;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                        } else {
                            i9 = i12;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                            z9 = false;
                        }
                    }
                } else {
                    i13 = i11;
                }
                if ((j7 & 404750336) == 0) {
                    i9 = i12;
                    c0Var = c0Var3;
                    z10 = z15;
                    i8 = i13;
                    z9 = false;
                } else {
                    if (o0Var != null) {
                        observableBoolean = o0Var.p3;
                    } else {
                        observableBoolean = null;
                    }
                    R(21, observableBoolean);
                    if (observableBoolean != null) {
                        i9 = i12;
                        z9 = observableBoolean.b;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                    } else {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    }
                }
            } else {
                i7 = i2;
                c0Var3 = c0Var4;
            }
            if ((j7 & 403308544) != 0) {
                if (o0Var != null) {
                    aVar2 = o0Var.f42917m;
                } else {
                    aVar2 = null;
                }
                z15 = z14;
                if (aVar2 != null) {
                    observableInt2 = aVar2.b;
                    observableInt3 = aVar2.f31291a;
                } else {
                    observableInt2 = null;
                    observableInt3 = null;
                }
                oVar2 = oVar;
                R(17, observableInt2);
                R(19, observableInt3);
                if (observableInt2 != null) {
                    i11 = observableInt2.b;
                } else {
                    i11 = 0;
                }
                if (observableInt3 != null) {
                }
                if ((j7 & 402655232) != 0) {
                    if (o0Var != null) {
                        observableBoolean2 = o0Var.n3;
                    } else {
                        observableBoolean2 = null;
                    }
                    i13 = i11;
                    R(11, observableBoolean2);
                    if (observableBoolean2 != null) {
                    }
                    if ((j7 & 404750336) == 0) {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    } else {
                        if (o0Var != null) {
                            observableBoolean = o0Var.p3;
                        } else {
                            observableBoolean = null;
                        }
                        R(21, observableBoolean);
                        if (observableBoolean != null) {
                            i9 = i12;
                            z9 = observableBoolean.b;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                        } else {
                            i9 = i12;
                            c0Var = c0Var3;
                            z10 = z15;
                            i8 = i13;
                            z9 = false;
                        }
                    }
                } else {
                    i13 = i11;
                }
                if ((j7 & 404750336) == 0) {
                    i9 = i12;
                    c0Var = c0Var3;
                    z10 = z15;
                    i8 = i13;
                    z9 = false;
                } else {
                    if (o0Var != null) {
                        observableBoolean = o0Var.p3;
                    } else {
                        observableBoolean = null;
                    }
                    R(21, observableBoolean);
                    if (observableBoolean != null) {
                        i9 = i12;
                        z9 = observableBoolean.b;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                    } else {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    }
                }
            } else {
                oVar2 = oVar;
                z15 = z14;
                i11 = 0;
            }
            if ((j7 & 402655232) != 0) {
                if (o0Var != null) {
                    observableBoolean2 = o0Var.n3;
                } else {
                    observableBoolean2 = null;
                }
                i13 = i11;
                R(11, observableBoolean2);
                if (observableBoolean2 != null) {
                }
                if ((j7 & 404750336) == 0) {
                    i9 = i12;
                    c0Var = c0Var3;
                    z10 = z15;
                    i8 = i13;
                    z9 = false;
                } else {
                    if (o0Var != null) {
                        observableBoolean = o0Var.p3;
                    } else {
                        observableBoolean = null;
                    }
                    R(21, observableBoolean);
                    if (observableBoolean != null) {
                        i9 = i12;
                        z9 = observableBoolean.b;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                    } else {
                        i9 = i12;
                        c0Var = c0Var3;
                        z10 = z15;
                        i8 = i13;
                        z9 = false;
                    }
                }
            } else {
                i13 = i11;
            }
            if ((j7 & 404750336) == 0) {
                i9 = i12;
                c0Var = c0Var3;
                z10 = z15;
                i8 = i13;
                z9 = false;
            } else {
                if (o0Var != null) {
                    observableBoolean = o0Var.p3;
                } else {
                    observableBoolean = null;
                }
                R(21, observableBoolean);
                if (observableBoolean != null) {
                    i9 = i12;
                    z9 = observableBoolean.b;
                    c0Var = c0Var3;
                    z10 = z15;
                    i8 = i13;
                } else {
                    i9 = i12;
                    c0Var = c0Var3;
                    z10 = z15;
                    i8 = i13;
                    z9 = false;
                }
            }
        } else {
            oVar2 = oVar;
            i7 = i2;
            i3 = i3;
            c0Var = null;
            z8 = false;
            z9 = false;
            z10 = false;
            i8 = 0;
            i9 = 0;
        }
        if ((j7 & 4294967296L) != 0) {
            ObservableBoolean observableBoolean10 = o0VarT4 != null ? o0VarT4.y3 : null;
            c0Var2 = c0Var;
            R(7, observableBoolean10);
            z11 = observableBoolean10 != null ? observableBoolean10.b : false;
            if ((j7 & FileUtils.ONE_GB) == 0) {
                z12 = false;
            } else {
                if (y1Var != null) {
                    observableInt = y1Var.f43031k;
                } else {
                    observableInt = null;
                }
                R(8, observableInt);
                if (observableInt != null) {
                    i10 = observableInt.b;
                } else {
                    i10 = 0;
                }
                if (i10 == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
            }
            j8 = j7 & 335545600;
            if (j8 != 0 || !z6) {
                z12 = false;
            }
            j9 = j7 & 335545472;
            if (j9 != 0 || !z6) {
                z11 = false;
            }
            if ((j7 & 352321536) != 0) {
                this.w.Z(eVar);
            }
            if (j8 != 0) {
                com.facebook.appevents.c.z0(this.x.f10142e, z12);
            }
            if ((j7 & 343932928) != 0) {
                this.x.Z(uVar);
            }
            if ((j7 & 268435456) != 0) {
                kotlin.jvm.internal.u.f(this.y, true, false);
                this.G.Z(false);
            }
            if ((j7 & 335544324) != 0) {
                com.facebook.appevents.c.z0(this.z, z);
                com.facebook.appevents.c.z0(this.L, z);
                com.facebook.appevents.c.z0(this.F, z2);
            }
            if ((j7 & 335544832) != 0) {
                appBarLayout = this.z;
                appBarLayout.getClass();
                if (z3) {
                    appBarLayout.setExpanded(true);
                }
            }
            if ((j7 & 335544320) != 0) {
                AppBarLayout appBarLayout2 = this.z;
                appBarLayout2.getClass();
                appBarLayout2.a(uVar3);
                in.swiggy.android.mvvm.bindingadapters.b.C0(this.A, uVar2);
                in.swiggy.android.commonapp.bindingadapters.c.o0(this.A, m0Var);
                in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, true, false, null, null, 0, 0, null, false, null);
                com.facebook.appevents.c.o0(this.E, r11);
                SearchBarItem searchBarItem = this.E;
                searchBarItem.getClass();
                aVar.getClass();
                searchBarItem.setDataModel(aVar);
                searchBarItem.q(true);
                this.I.Z(oVar2);
            }
            if ((j7 & j4) != 0) {
                kotlin.jvm.internal.m.Y(this.A, i7);
            }
            if ((j7 & 335544336) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.B0(this.A, i3);
            }
            if ((j7 & j3) != 0) {
                in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, observableArrayList);
            }
            if ((j7 & 335544322) != 0) {
                in.swiggy.android.mxn.bindingadapters.w.u(this.A, fVar, z5);
            }
            if ((j7 & 335609920) != 0) {
                in.swiggy.android.foodcartcommons.services.c.R(this.A, i6, i5);
            }
            if ((j7 & j5) != 0) {
                in.swiggy.android.commonapp.bindingadapters.c.l0(this.A, i4, false);
            }
            if (j9 != 0) {
                com.facebook.appevents.c.z0(this.B, z11);
            }
            if ((j7 & 335545344) != 0) {
                com.facebook.appevents.c.z0(this.C, z6);
            }
            if ((j7 & j6) != 0) {
                if (this.D.m()) {
                    z13 = z7;
                } else {
                    z13 = z7;
                    com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z13);
                }
                if (this.D.m()) {
                    ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z13));
                }
                com.facebook.appevents.c.z0(this.M, z13);
            }
            if ((j7 & 335548416) != 0 && this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(225, fVar2);
            }
            if ((j7 & 335577088) != 0) {
                com.facebook.appevents.c.z0(this.E, z4);
            }
            if ((j7 & 402655232) != 0) {
                this.H.setEnabled(z8);
            }
            if ((j7 & 402653192) != 0) {
                com.facebook.appevents.c.z0(this.H, z10);
            }
            if ((j7 & 404750336) != 0) {
                in.swiggy.android.menu.header.s.J(this.H, z9);
            }
            if ((j7 & 402653184) != 0) {
                in.swiggy.android.menu.header.s.I(this.H, c0Var2);
            }
            if ((j7 & 403308544) != 0) {
                com.facebook.appevents.c.p0(this.H, i9, i8);
            }
            this.I.h();
            this.w.h();
            this.x.h();
            this.G.h();
            zVar = (androidx.databinding.z) this.D.b;
            if (zVar != null) {
                zVar.h();
            }
        }
        c0Var2 = c0Var;
        if ((j7 & FileUtils.ONE_GB) == 0) {
            z12 = false;
        } else {
            if (y1Var != null) {
                observableInt = y1Var.f43031k;
            } else {
                observableInt = null;
            }
            R(8, observableInt);
            if (observableInt != null) {
                i10 = observableInt.b;
            } else {
                i10 = 0;
            }
            if (i10 == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        j8 = j7 & 335545600;
        if (j8 != 0) {
            z12 = false;
        } else {
            z12 = false;
        }
        j9 = j7 & 335545472;
        if (j9 != 0) {
            z11 = false;
        } else {
            z11 = false;
        }
        if ((j7 & 352321536) != 0) {
            this.w.Z(eVar);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.x.f10142e, z12);
        }
        if ((j7 & 343932928) != 0) {
            this.x.Z(uVar);
        }
        if ((j7 & 268435456) != 0) {
            kotlin.jvm.internal.u.f(this.y, true, false);
            this.G.Z(false);
        }
        if ((j7 & 335544324) != 0) {
            com.facebook.appevents.c.z0(this.z, z);
            com.facebook.appevents.c.z0(this.L, z);
            com.facebook.appevents.c.z0(this.F, z2);
        }
        if ((j7 & 335544832) != 0) {
            appBarLayout = this.z;
            appBarLayout.getClass();
            if (z3) {
                appBarLayout.setExpanded(true);
            }
        }
        if ((j7 & 335544320) != 0) {
            AppBarLayout appBarLayout3 = this.z;
            appBarLayout3.getClass();
            appBarLayout3.a(uVar3);
            in.swiggy.android.mvvm.bindingadapters.b.C0(this.A, uVar2);
            in.swiggy.android.commonapp.bindingadapters.c.o0(this.A, m0Var);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, true, false, null, null, 0, 0, null, false, null);
            com.facebook.appevents.c.o0(this.E, r11);
            SearchBarItem searchBarItem2 = this.E;
            searchBarItem2.getClass();
            aVar.getClass();
            searchBarItem2.setDataModel(aVar);
            searchBarItem2.q(true);
            this.I.Z(oVar2);
        }
        if ((j7 & j4) != 0) {
            kotlin.jvm.internal.m.Y(this.A, i7);
        }
        if ((j7 & 335544336) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.B0(this.A, i3);
        }
        if ((j7 & j3) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, observableArrayList);
        }
        if ((j7 & 335544322) != 0) {
            in.swiggy.android.mxn.bindingadapters.w.u(this.A, fVar, z5);
        }
        if ((j7 & 335609920) != 0) {
            in.swiggy.android.foodcartcommons.services.c.R(this.A, i6, i5);
        }
        if ((j7 & j5) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.l0(this.A, i4, false);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.B, z11);
        }
        if ((j7 & 335545344) != 0) {
            com.facebook.appevents.c.z0(this.C, z6);
        }
        if ((j7 & j6) != 0) {
            if (this.D.m()) {
                z13 = z7;
                com.facebook.appevents.c.z0((ViewStub) this.D.f6552a, z13);
            } else {
                z13 = z7;
            }
            if (this.D.m()) {
                ((androidx.databinding.z) this.D.b).N(96, Boolean.valueOf(z13));
            }
            com.facebook.appevents.c.z0(this.M, z13);
        }
        if ((j7 & 335548416) != 0) {
            ((androidx.databinding.z) this.D.b).N(225, fVar2);
        }
        if ((j7 & 335577088) != 0) {
            com.facebook.appevents.c.z0(this.E, z4);
        }
        if ((j7 & 402655232) != 0) {
            this.H.setEnabled(z8);
        }
        if ((j7 & 402653192) != 0) {
            com.facebook.appevents.c.z0(this.H, z10);
        }
        if ((j7 & 404750336) != 0) {
            in.swiggy.android.menu.header.s.J(this.H, z9);
        }
        if ((j7 & 402653184) != 0) {
            in.swiggy.android.menu.header.s.I(this.H, c0Var2);
        }
        if ((j7 & 403308544) != 0) {
            com.facebook.appevents.c.p0(this.H, i9, i8);
        }
        this.I.h();
        this.w.h();
        this.x.h();
        this.G.h();
        zVar = (androidx.databinding.z) this.D.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.I.p() || this.w.p() || this.x.p() || this.G.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = 268435456L;
        }
        this.I.t();
        this.w.t();
        this.x.t();
        this.G.t();
        C();
    }
}
