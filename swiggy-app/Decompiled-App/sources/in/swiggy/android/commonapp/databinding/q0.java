package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import com.appsflyer.attribution.RequestError;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z c0;
    public static final SparseIntArray p0;
    public final AppBarLayout A;
    public final CollapsingToolbarLayout B;
    public final CoordinatorLayout C;
    public final c1 D;
    public final FrameLayout E;
    public final View F;
    public final androidx.compose.runtime.internal.b G;
    public final in.swiggy.android.mndutils.databinding.b H;
    public final androidx.compose.runtime.internal.b I;
    public final androidx.compose.runtime.internal.b J;
    public final FrameLayout K;
    public final c3 L;
    public final FrameLayout M;
    public final in.swiggy.android.foodcommons.databinding.a N;
    public final d1 O;
    public final e1 P;
    public final d1 Q;
    public final s7 R;
    public final s7 S;
    public in.swiggy.android.discovery.pageviewmodels.k T;
    public final FrameLayout U;
    public final LinearLayout V;
    public final LinearLayout W;
    public p0 X;
    public long Y;
    public long Z;
    public final LinearLayout w;
    public final View x;
    public final e1 y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(27);
        c0 = zVar;
        zVar.Q(2, new String[]{"item_address_selector_with_back"}, new int[]{15}, new int[]{in.swiggy.android.commonapp.i.item_address_selector_with_back});
        zVar.Q(3, new String[]{"discovery_sort_facets_view"}, new int[]{18}, new int[]{in.swiggy.android.commonapp.i.discovery_sort_facets_view});
        zVar.Q(4, new String[]{"discovery_search_bar_layout", "wish_list_bookmark_box"}, new int[]{16, 17}, new int[]{in.swiggy.android.commonapp.i.discovery_search_bar_layout, in.swiggy.android.commonapp.i.wish_list_bookmark_box});
        zVar.Q(5, new String[]{"discovery_search_bar_layout", "wish_list_bookmark_box"}, new int[]{19, 20}, new int[]{in.swiggy.android.commonapp.i.discovery_search_bar_layout, in.swiggy.android.commonapp.i.wish_list_bookmark_box});
        zVar.Q(6, new String[]{"discovery_listing_container", "dineout_no_internet_error_layout"}, new int[]{21, 23}, new int[]{in.swiggy.android.commonapp.i.discovery_listing_container, in.swiggy.android.mndutils.k.dineout_no_internet_error_layout});
        zVar.Q(7, new String[]{"back_to_top"}, new int[]{22}, new int[]{in.swiggy.android.foodcommons.f.back_to_top});
        zVar.Q(11, new String[]{"discovery_sort_facets_view"}, new int[]{24}, new int[]{in.swiggy.android.commonapp.i.discovery_sort_facets_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        p0 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_dineout_error_layout, 8);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_instamart_error_layout, 9);
        sparseIntArray.put(in.swiggy.android.commonapp.h.include_food_error_layout, 14);
        sparseIntArray.put(in.swiggy.android.commonapp.h.disc_collapsing_toolbar, 25);
        sparseIntArray.put(in.swiggy.android.commonapp.h.address_tool_tip_anchor, 26);
    }

    public q0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 27, c0, p0);
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        View view2 = (View) objArrX[26];
        e1 e1Var = (e1) objArrX[18];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[6];
        AppBarLayout appBarLayout = (AppBarLayout) objArrX[1];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) objArrX[25];
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) objArrX[0];
        c1 c1Var = (c1) objArrX[21];
        FrameLayout frameLayout = (FrameLayout) objArrX[13];
        View view3 = (View) objArrX[12];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[8]);
        in.swiggy.android.mndutils.databinding.b bVar2 = (in.swiggy.android.mndutils.databinding.b) objArrX[23];
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[14]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[9]);
        FrameLayout frameLayout2 = (FrameLayout) objArrX[10];
        c3 c3Var = (c3) objArrX[15];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[7];
        in.swiggy.android.foodcommons.databinding.a aVar = (in.swiggy.android.foodcommons.databinding.a) objArrX[22];
        d1 d1Var = (d1) objArrX[16];
        e1 e1Var2 = (e1) objArrX[24];
        d1 d1Var2 = (d1) objArrX[19];
        s7 s7Var = (s7) objArrX[17];
        s7 s7Var2 = (s7) objArrX[20];
        super(43, view, gVar);
        this.w = linearLayout;
        this.x = view2;
        this.y = e1Var;
        this.z = constraintLayout;
        this.A = appBarLayout;
        this.B = collapsingToolbarLayout;
        this.C = coordinatorLayout;
        this.D = c1Var;
        this.E = frameLayout;
        this.F = view3;
        this.G = bVar;
        this.H = bVar2;
        this.I = bVar3;
        this.J = bVar4;
        this.K = frameLayout2;
        this.L = c3Var;
        this.M = frameLayout3;
        this.N = aVar;
        this.O = d1Var;
        this.P = e1Var2;
        this.Q = d1Var2;
        this.R = s7Var;
        this.S = s7Var2;
        this.Y = -1L;
        this.Z = -1L;
        linearLayout.setTag(null);
        if (e1Var != null) {
            e1Var.f10148k = this;
        }
        constraintLayout.setTag(null);
        appBarLayout.setTag(null);
        coordinatorLayout.setTag(null);
        if (c1Var != null) {
            c1Var.f10148k = this;
        }
        frameLayout.setTag(null);
        view3.setTag(null);
        bVar.f6555e = this;
        if (bVar2 != null) {
            bVar2.f10148k = this;
        }
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        frameLayout2.setTag(null);
        if (c3Var != null) {
            c3Var.f10148k = this;
        }
        FrameLayout frameLayout4 = (FrameLayout) objArrX[11];
        this.U = frameLayout4;
        frameLayout4.setTag(null);
        LinearLayout linearLayout2 = (LinearLayout) objArrX[3];
        this.V = linearLayout2;
        linearLayout2.setTag(null);
        ((LinearLayout) objArrX[4]).setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrX[5];
        this.W = linearLayout3;
        linearLayout3.setTag(null);
        frameLayout3.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        if (d1Var != null) {
            d1Var.f10148k = this;
        }
        if (e1Var2 != null) {
            e1Var2.f10148k = this;
        }
        if (d1Var2 != null) {
            d1Var2.f10148k = this;
        }
        if (s7Var != null) {
            s7Var.f10148k = this;
        }
        if (s7Var2 != null) {
            s7Var2.f10148k = this;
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
                    this.Y |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 34359738368L;
                    break;
                }
                return true;
            case 36:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 68719476736L;
                    break;
                }
                return true;
            case 37:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 137438953472L;
                    break;
                }
                return true;
            case 38:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 274877906944L;
                    break;
                }
                return true;
            case 39:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 549755813888L;
                    break;
                }
                return true;
            case 40:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= FileUtils.ONE_TB;
                    break;
                }
                return true;
            case RequestError.NO_DEV_KEY /* 41 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 2199023255552L;
                    break;
                }
                return true;
            case 42:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Y |= 4398046511104L;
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
        this.L.J(lifecycleOwner);
        this.O.J(lifecycleOwner);
        this.R.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.Q.J(lifecycleOwner);
        this.S.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.N.J(lifecycleOwner);
        this.H.J(lifecycleOwner);
        this.P.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (224 != i2) {
                return false;
            }
            ((Integer) obj).intValue();
            return true;
        }
        this.T = (in.swiggy.android.discovery.pageviewmodels.k) obj;
        synchronized (this) {
            this.Y |= 8796093022208L;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x019a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x019c  */
    /* JADX WARN: Code duplicated, block: B:127:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:132:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:133:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:135:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:137:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:138:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:139:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:142:0x01e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:145:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:153:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:154:0x020f  */
    /* JADX WARN: Code duplicated, block: B:155:0x0214  */
    /* JADX WARN: Code duplicated, block: B:158:0x0219  */
    /* JADX WARN: Code duplicated, block: B:160:0x0233  */
    /* JADX WARN: Code duplicated, block: B:163:0x024a  */
    /* JADX WARN: Code duplicated, block: B:164:0x024f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0252  */
    /* JADX WARN: Code duplicated, block: B:167:0x0257  */
    /* JADX WARN: Code duplicated, block: B:169:0x025a  */
    /* JADX WARN: Code duplicated, block: B:170:0x025f  */
    /* JADX WARN: Code duplicated, block: B:173:0x026b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x026d  */
    /* JADX WARN: Code duplicated, block: B:176:0x0272  */
    /* JADX WARN: Code duplicated, block: B:179:0x027b  */
    /* JADX WARN: Code duplicated, block: B:180:0x0280  */
    /* JADX WARN: Code duplicated, block: B:182:0x0283 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:183:0x0285  */
    /* JADX WARN: Code duplicated, block: B:185:0x028b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0293  */
    /* JADX WARN: Code duplicated, block: B:189:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:191:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:192:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:195:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:196:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:198:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:201:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:202:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:205:0x02fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:206:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:208:0x0307  */
    /* JADX WARN: Code duplicated, block: B:211:0x0318 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:212:0x031a  */
    /* JADX WARN: Code duplicated, block: B:214:0x031f  */
    /* JADX WARN: Code duplicated, block: B:217:0x032d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:218:0x032f  */
    /* JADX WARN: Code duplicated, block: B:220:0x0334  */
    /* JADX WARN: Code duplicated, block: B:223:0x0342 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:224:0x0344  */
    /* JADX WARN: Code duplicated, block: B:226:0x034c  */
    /* JADX WARN: Code duplicated, block: B:227:0x0350  */
    /* JADX WARN: Code duplicated, block: B:230:0x0363 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:231:0x0365  */
    /* JADX WARN: Code duplicated, block: B:233:0x036a  */
    /* JADX WARN: Code duplicated, block: B:236:0x0373  */
    /* JADX WARN: Code duplicated, block: B:237:0x037a  */
    /* JADX WARN: Code duplicated, block: B:240:0x0381  */
    /* JADX WARN: Code duplicated, block: B:241:0x0383  */
    /* JADX WARN: Code duplicated, block: B:243:0x0386 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0388  */
    /* JADX WARN: Code duplicated, block: B:246:0x038e  */
    /* JADX WARN: Code duplicated, block: B:249:0x0396  */
    /* JADX WARN: Code duplicated, block: B:250:0x03a3  */
    /* JADX WARN: Code duplicated, block: B:252:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:253:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:254:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:257:0x03e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:260:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:263:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:264:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:268:0x0408  */
    /* JADX WARN: Code duplicated, block: B:270:0x040c  */
    /* JADX WARN: Code duplicated, block: B:272:0x0411  */
    /* JADX WARN: Code duplicated, block: B:275:0x041a  */
    /* JADX WARN: Code duplicated, block: B:276:0x041f  */
    /* JADX WARN: Code duplicated, block: B:278:0x0422 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:279:0x0424  */
    /* JADX WARN: Code duplicated, block: B:281:0x0429  */
    /* JADX WARN: Code duplicated, block: B:282:0x042c  */
    /* JADX WARN: Code duplicated, block: B:285:0x043a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:286:0x043c  */
    /* JADX WARN: Code duplicated, block: B:288:0x0443  */
    /* JADX WARN: Code duplicated, block: B:290:0x044b  */
    /* JADX WARN: Code duplicated, block: B:293:0x0459 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:294:0x045b  */
    /* JADX WARN: Code duplicated, block: B:296:0x0462  */
    /* JADX WARN: Code duplicated, block: B:299:0x046b  */
    /* JADX WARN: Code duplicated, block: B:300:0x0470  */
    /* JADX WARN: Code duplicated, block: B:304:0x047e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:305:0x0480  */
    /* JADX WARN: Code duplicated, block: B:306:0x0485  */
    /* JADX WARN: Code duplicated, block: B:308:0x0488  */
    /* JADX WARN: Code duplicated, block: B:310:0x048f  */
    /* JADX WARN: Code duplicated, block: B:313:0x0498  */
    /* JADX WARN: Code duplicated, block: B:314:0x049d  */
    /* JADX WARN: Code duplicated, block: B:318:0x04ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:324:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:325:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:327:0x04cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:328:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:331:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:332:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:333:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:336:0x0536 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x0538  */
    /* JADX WARN: Code duplicated, block: B:338:0x0541  */
    /* JADX WARN: Code duplicated, block: B:340:0x0546  */
    /* JADX WARN: Code duplicated, block: B:342:0x0556  */
    /* JADX WARN: Code duplicated, block: B:345:0x0567  */
    /* JADX WARN: Code duplicated, block: B:346:0x056c  */
    /* JADX WARN: Code duplicated, block: B:348:0x056f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:349:0x0571  */
    /* JADX WARN: Code duplicated, block: B:351:0x0576  */
    /* JADX WARN: Code duplicated, block: B:353:0x057b  */
    /* JADX WARN: Code duplicated, block: B:354:0x0582  */
    /* JADX WARN: Code duplicated, block: B:356:0x058e  */
    /* JADX WARN: Code duplicated, block: B:359:0x05a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:360:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:361:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:364:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:366:0x05ba  */
    /* JADX WARN: Code duplicated, block: B:369:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:370:0x05c8  */
    /* JADX WARN: Code duplicated, block: B:372:0x05cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:373:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:376:0x0611  */
    /* JADX WARN: Code duplicated, block: B:377:0x0614  */
    /* JADX WARN: Code duplicated, block: B:400:0x0701 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:401:0x0703  */
    /* JADX WARN: Code duplicated, block: B:402:0x0708  */
    /* JADX WARN: Code duplicated, block: B:405:0x0712  */
    /* JADX WARN: Code duplicated, block: B:407:0x0716  */
    /* JADX WARN: Code duplicated, block: B:409:0x071b  */
    /* JADX WARN: Code duplicated, block: B:412:0x0724  */
    /* JADX WARN: Code duplicated, block: B:415:0x0733 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:416:0x0735  */
    /* JADX WARN: Code duplicated, block: B:418:0x073b  */
    /* JADX WARN: Code duplicated, block: B:419:0x073f  */
    /* JADX WARN: Code duplicated, block: B:422:0x074c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:423:0x074e  */
    /* JADX WARN: Code duplicated, block: B:424:0x0751  */
    /* JADX WARN: Code duplicated, block: B:427:0x0759  */
    /* JADX WARN: Code duplicated, block: B:428:0x075e  */
    /* JADX WARN: Code duplicated, block: B:431:0x0767 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:432:0x0769  */
    /* JADX WARN: Code duplicated, block: B:433:0x076e  */
    /* JADX WARN: Code duplicated, block: B:435:0x0771  */
    /* JADX WARN: Code duplicated, block: B:437:0x0776  */
    /* JADX WARN: Code duplicated, block: B:440:0x077e  */
    /* JADX WARN: Code duplicated, block: B:441:0x0783  */
    /* JADX WARN: Code duplicated, block: B:444:0x078f  */
    /* JADX WARN: Code duplicated, block: B:449:0x079e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:450:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:453:0x07aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:454:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:456:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:459:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:460:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:464:0x07cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:465:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:466:0x07d1  */
    /* JADX WARN: Code duplicated, block: B:469:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:500:0x083d A[PHI: r18
  0x083d: PHI (r18v2 long) = (r18v1 long), (r18v23 long) binds: [B:488:0x0824, B:497:0x0837] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:606:0x09c8 A[PHI: r12 r18 r54
  0x09c8: PHI (r12v48 boolean) = (r12v29 boolean), (r12v49 boolean) binds: [B:620:0x09f5, B:605:0x09c5] A[DONT_GENERATE, DONT_INLINE]
  0x09c8: PHI (r18v11 long) = (r18v7 long), (r18v6 long) binds: [B:620:0x09f5, B:605:0x09c5] A[DONT_GENERATE, DONT_INLINE]
  0x09c8: PHI (r54v28 androidx.databinding.ObservableBoolean) = (r54v26 androidx.databinding.ObservableBoolean), (r54v31 androidx.databinding.ObservableBoolean) binds: [B:620:0x09f5, B:605:0x09c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:607:0x09ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:608:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:610:0x09d5  */
    /* JADX WARN: Code duplicated, block: B:613:0x09de  */
    /* JADX WARN: Code duplicated, block: B:614:0x09e3  */
    /* JADX WARN: Code duplicated, block: B:616:0x09e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:617:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:618:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:621:0x09f7  */
    /* JADX WARN: Code duplicated, block: B:624:0x0a04 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:625:0x0a06  */
    /* JADX WARN: Code duplicated, block: B:627:0x0a15  */
    /* JADX WARN: Code duplicated, block: B:630:0x0a1e  */
    /* JADX WARN: Code duplicated, block: B:632:0x0a25  */
    /* JADX WARN: Code duplicated, block: B:635:0x0a31 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:636:0x0a33  */
    /* JADX WARN: Code duplicated, block: B:639:0x0a44  */
    /* JADX WARN: Code duplicated, block: B:642:0x0a55 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:643:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:646:0x0a63  */
    /* JADX WARN: Code duplicated, block: B:647:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:700:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:702:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:704:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:707:0x0b1f  */
    /* JADX WARN: Code duplicated, block: B:708:0x0b24  */
    /* JADX WARN: Code duplicated, block: B:712:0x0b31 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:713:0x0b33  */
    /* JADX WARN: Code duplicated, block: B:714:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:716:0x0b3a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:718:0x0b3d  */
    /* JADX WARN: Code duplicated, block: B:720:0x0b41 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:721:0x0b43  */
    /* JADX WARN: Code duplicated, block: B:723:0x0b49  */
    /* JADX WARN: Code duplicated, block: B:724:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:727:0x0b5a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:728:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:730:0x0b5f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:731:0x0b61  */
    /* JADX WARN: Code duplicated, block: B:733:0x0b67  */
    /* JADX WARN: Code duplicated, block: B:734:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:737:0x0b77 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:739:0x0b7a  */
    /* JADX WARN: Code duplicated, block: B:741:0x0b7e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:742:0x0b80  */
    /* JADX WARN: Code duplicated, block: B:744:0x0b85  */
    /* JADX WARN: Code duplicated, block: B:745:0x0b88  */
    /* JADX WARN: Code duplicated, block: B:748:0x0b93 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:749:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:750:0x0b9a  */
    /* JADX WARN: Code duplicated, block: B:752:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:754:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:757:0x0bb6  */
    /* JADX WARN: Code duplicated, block: B:759:0x0bbd  */
    /* JADX WARN: Code duplicated, block: B:761:0x0bc2  */
    /* JADX WARN: Code duplicated, block: B:764:0x0bcf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:765:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:767:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:769:0x0be0  */
    /* JADX WARN: Code duplicated, block: B:772:0x0be8  */
    /* JADX WARN: Code duplicated, block: B:775:0x0bf3  */
    /* JADX WARN: Code duplicated, block: B:778:0x0c00 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:779:0x0c02  */
    /* JADX WARN: Code duplicated, block: B:782:0x0c13  */
    /* JADX WARN: Code duplicated, block: B:784:0x0c1c  */
    /* JADX WARN: Code duplicated, block: B:786:0x0c23 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:788:0x0c26  */
    /* JADX WARN: Code duplicated, block: B:790:0x0c2b  */
    /* JADX WARN: Code duplicated, block: B:792:0x0c2e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:794:0x0c31  */
    /* JADX WARN: Code duplicated, block: B:796:0x0c34 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:798:0x0c37  */
    /* JADX WARN: Code duplicated, block: B:800:0x0c3b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:801:0x0c3d  */
    /* JADX WARN: Code duplicated, block: B:803:0x0c42  */
    /* JADX WARN: Code duplicated, block: B:804:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:807:0x0c4f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:808:0x0c51  */
    /* JADX WARN: Code duplicated, block: B:810:0x0c5c  */
    /* JADX WARN: Code duplicated, block: B:813:0x0c67  */
    /* JADX WARN: Code duplicated, block: B:815:0x0c6e  */
    /* JADX WARN: Code duplicated, block: B:817:0x0c73  */
    /* JADX WARN: Code duplicated, block: B:820:0x0c83 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:822:0x0c86  */
    /* JADX WARN: Code duplicated, block: B:825:0x0c92  */
    /* JADX WARN: Code duplicated, block: B:826:0x0c9b  */
    /* JADX WARN: Code duplicated, block: B:829:0x0ca8  */
    /* JADX WARN: Code duplicated, block: B:832:0x0cc2  */
    /* JADX WARN: Code duplicated, block: B:834:0x0ce6  */
    /* JADX WARN: Code duplicated, block: B:838:0x0d26  */
    /* JADX WARN: Code duplicated, block: B:841:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:844:0x0d51  */
    /* JADX WARN: Code duplicated, block: B:849:0x0d6d  */
    /* JADX WARN: Code duplicated, block: B:852:0x0d80  */
    /* JADX WARN: Code duplicated, block: B:855:0x0d92  */
    /* JADX WARN: Code duplicated, block: B:857:0x0d99  */
    /* JADX WARN: Code duplicated, block: B:860:0x0da8  */
    /* JADX WARN: Code duplicated, block: B:862:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:865:0x0dc7  */
    /* JADX WARN: Code duplicated, block: B:868:0x0de6  */
    /* JADX WARN: Code duplicated, block: B:870:0x0df5  */
    /* JADX WARN: Code duplicated, block: B:873:0x0e06  */
    /* JADX WARN: Code duplicated, block: B:876:0x0e1e  */
    /* JADX WARN: Code duplicated, block: B:879:0x0e30  */
    /* JADX WARN: Code duplicated, block: B:881:0x0e38  */
    /* JADX WARN: Code duplicated, block: B:882:0x0e44  */
    /* JADX WARN: Code duplicated, block: B:885:0x0e4e  */
    /* JADX WARN: Code duplicated, block: B:888:0x0e66  */
    /* JADX WARN: Code duplicated, block: B:890:0x0e6e  */
    /* JADX WARN: Code duplicated, block: B:891:0x0e7a  */
    /* JADX WARN: Code duplicated, block: B:894:0x0e84  */
    /* JADX WARN: Code duplicated, block: B:897:0x0e98  */
    /* JADX WARN: Code duplicated, block: B:900:0x0eae  */
    /* JADX WARN: Code duplicated, block: B:902:0x0eb6  */
    /* JADX WARN: Code duplicated, block: B:903:0x0ec2  */
    /* JADX WARN: Code duplicated, block: B:906:0x0ecc  */
    /* JADX WARN: Code duplicated, block: B:909:0x0ee4  */
    /* JADX WARN: Code duplicated, block: B:912:0x0ef6  */
    /* JADX WARN: Code duplicated, block: B:915:0x0f08  */
    /* JADX WARN: Code duplicated, block: B:918:0x0f24  */
    /* JADX WARN: Code duplicated, block: B:921:0x0f36  */
    /* JADX WARN: Code duplicated, block: B:924:0x0f4b  */
    /* JADX WARN: Code duplicated, block: B:927:0x0f5d  */
    /* JADX WARN: Code duplicated, block: B:930:0x0fab  */
    /* JADX WARN: Code duplicated, block: B:933:0x0fbc  */
    /* JADX WARN: Code duplicated, block: B:936:0x0fcd  */
    /* JADX WARN: Code duplicated, block: B:943:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:606:0x09c8, please report this as an issue */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        int i2;
        in.swiggy.android.viewmodelfactoryutils.d dVar;
        in.swiggy.android.discovery.backToTop.c cVar;
        int i3;
        p0 p0Var;
        in.swiggy.android.discovery.usecases.b2 b2Var;
        androidx.recyclerview.widget.i1 i1Var;
        int i4;
        boolean z;
        int i5;
        boolean z2;
        boolean z3;
        in.swiggy.android.discovery.usecases.f fVar;
        com.google.android.material.appbar.f fVar2;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean zE;
        in.swiggy.android.discovery.usecases.y yVar;
        float f2;
        ObservableBoolean observableBoolean;
        float f3;
        boolean z7;
        boolean z8;
        boolean zE2;
        int i6;
        boolean z9;
        boolean zE3;
        ObservableBoolean observableBoolean2;
        boolean z10;
        boolean zE4;
        in.swiggy.android.doutils.viewmodels.b bVarE4;
        boolean zE5;
        float f4;
        float f5;
        ObservableBoolean observableBooleanI4;
        in.swiggy.android.discovery.usecases.o0 o0VarT4;
        ObservableBoolean observableBooleanP4;
        in.swiggy.android.clusterwidget.masthead.i iVarL4;
        int i7;
        androidx.databinding.n nVar;
        int i8;
        boolean z11;
        boolean z12;
        in.swiggy.android.discovery.usecases.y yVarS4;
        boolean z13;
        boolean z14;
        boolean zE6;
        boolean z15;
        in.swiggy.android.clusterwidget.themedrop.c cVarF4;
        ObservableInt observableInt;
        ObservableBoolean observableBoolean3;
        ObservableBoolean observableBoolean4;
        long j7;
        int iE;
        long j8;
        int i9;
        in.swiggy.android.clusterwidget.masthead.i iVar;
        in.swiggy.android.discovery.usecases.y yVar2;
        int iE2;
        in.swiggy.android.discovery.usecases.y yVar3;
        ObservableBoolean observableBoolean5;
        boolean zE7;
        ObservableInt observableIntE;
        int i10;
        int i11;
        boolean z16;
        boolean z17;
        boolean z18;
        ObservableBoolean observableBooleanS3;
        boolean zE8;
        long j9;
        ObservableBoolean observableBooleanZ4;
        ObservableBoolean observableBoolean6;
        boolean zE9;
        boolean z19;
        boolean z20;
        ObservableBoolean observableBooleanD5;
        boolean zE10;
        ObservableBoolean observableBooleanD6;
        boolean zE11;
        boolean z21;
        in.swiggy.android.discovery.usecases.o0 o0Var;
        ObservableBoolean observableBoolean7;
        ObservableBoolean observableBoolean8;
        long j10;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean zE12;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean zE13;
        long j11;
        long j12;
        boolean z30;
        boolean z31;
        in.swiggy.android.doutils.viewmodels.b bVar;
        boolean z32;
        boolean z33;
        boolean z34;
        long j13;
        boolean z35;
        androidx.databinding.n nVar2;
        boolean z36;
        boolean z37;
        AppBarLayout appBarLayout;
        ObservableBoolean observableBooleanH4;
        boolean zE14;
        long j14;
        ObservableBoolean observableBoolean9;
        ObservableBoolean observableBooleanS4;
        in.swiggy.android.discovery.usecases.t1 t1VarW4;
        ObservableBoolean observableBooleanY3;
        boolean zE15;
        long j15;
        long j16;
        long j17;
        ObservableBoolean observableBoolean10;
        boolean zE16;
        int iE3;
        int i12;
        int i13;
        boolean zE17;
        boolean z38;
        in.swiggy.android.discovery.usecases.y yVarS5;
        com.google.android.material.appbar.f fVarY3;
        long j18;
        boolean zE18;
        in.swiggy.android.discovery.usecases.b2 b2VarY4;
        int iE4;
        long j19;
        boolean z39;
        boolean z40;
        int i14;
        boolean z41;
        ObservableBoolean observableBoolean11;
        in.swiggy.android.discovery.usecases.f fVar3;
        in.swiggy.android.doutils.viewmodels.b bVarE5;
        p0 p0Var2;
        in.swiggy.android.viewmodelfactoryutils.d dVarC;
        boolean z42;
        float dimension;
        float f6;
        ObservableBoolean observableBoolean12;
        float f7;
        in.swiggy.android.discovery.usecases.o0 o0Var2;
        androidx.databinding.n nVar3;
        boolean z43;
        int iE5;
        long j20;
        in.swiggy.android.discovery.backToTop.c cVar2;
        boolean zE19;
        float fD;
        long j21;
        in.swiggy.android.clusterwidget.masthead.i iVarL5;
        ObservableBoolean observableBoolean13;
        boolean zE20;
        long j22;
        in.swiggy.android.discovery.backToTop.c cVarF5;
        ObservableField observableField;
        ObservableBoolean observableBoolean14;
        Float f8;
        long j23;
        in.swiggy.android.discovery.usecases.o0 o0VarT5;
        p0 p0Var3;
        boolean zE21;
        boolean z44;
        int iE6;
        boolean z45;
        ObservableBoolean observableBoolean15;
        in.swiggy.android.discovery.usecases.f fVarB4;
        ObservableBoolean observableBooleanI5;
        boolean zE22;
        long j24;
        float dimension2;
        boolean zE23;
        long j25;
        androidx.databinding.n nVarM4;
        boolean zE24;
        long j26;
        ObservableBoolean observableBooleanP5;
        boolean zE25;
        long j27;
        in.swiggy.android.clusterwidget.usecase.a aVarG4;
        ObservableInt observableIntA;
        ObservableBoolean observableBooleanQ4;
        ObservableBoolean observableBoolean16;
        long j28;
        ObservableBoolean observableBooleanD4;
        ObservableField observableField2;
        Integer num;
        boolean z46;
        FrameLayout frameLayout;
        float dimension3;
        long j29;
        long j30;
        long j31;
        long j32;
        long j33;
        ObservableBoolean observableBoolean17;
        ObservableBoolean observableBoolean18;
        ObservableInt observableInt2;
        boolean zE26;
        boolean zE27;
        long j34;
        boolean zE28;
        FrameLayout frameLayout2;
        long j35;
        ObservableBoolean observableBooleanK4;
        in.swiggy.android.viewmodelfactoryutils.error.j jVarN4;
        synchronized (this) {
            j2 = this.Y;
            this.Y = 0L;
            j3 = this.Z;
            this.Z = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.k kVar = this.T;
        if ((52219956805591L & j2) != 0) {
            if ((43997691642177L & j2) != 0) {
                yVarS5 = kVar != null ? kVar.s4() : null;
                long j36 = 43997682729217L & j2;
                if (j36 != 0) {
                    ObservableBoolean observableBoolean19 = yVarS5 != null ? yVarS5.g1 : null;
                    R(0, observableBoolean19);
                    zE17 = observableBoolean19 != null ? observableBoolean19.e() : false;
                    if (j36 != 0) {
                        j3 |= zE17 ? 131072L : 65536L;
                    }
                } else {
                    zE17 = false;
                }
                long j37 = j2 & 43980465111104L;
                j4 = 0;
                if (j37 != 0) {
                    observableBoolean = yVarS5 != null ? yVarS5.W1 : null;
                    R(6, observableBoolean);
                    zE16 = observableBoolean != null ? observableBoolean.e() : false;
                    if (j37 != 0) {
                        j3 |= zE16 ? 524288L : 262144L;
                    }
                    i13 = zE16 ? 0 : 8;
                } else {
                    zE16 = false;
                    i13 = 0;
                    observableBoolean = null;
                }
                fVarY3 = ((j2 & 43980465111040L) == 0 || yVarS5 == null) ? null : yVarS5.Y3();
                if ((j2 & 43980465635328L) == 0) {
                    iE3 = 0;
                } else {
                    ObservableInt observableIntT3 = yVarS5 != null ? yVarS5.T3() : null;
                    R(19, observableIntT3);
                    if (observableIntT3 != null) {
                        iE3 = observableIntT3.e();
                    } else {
                        iE3 = 0;
                    }
                }
                long j38 = j2 & 43980473499712L;
                if (j38 != 0) {
                    ObservableBoolean observableBoolean20 = yVarS5 != null ? yVarS5.Y1 : null;
                    R(23, observableBoolean20);
                    boolean zE29 = observableBoolean20 != null ? observableBoolean20.e() : false;
                    long j39 = j2 & 43980473499648L;
                    if (j39 != 0) {
                        j3 |= zE29 ? 8L : 4L;
                    }
                    i12 = (j39 == 0 || zE29) ? 0 : 8;
                    z38 = !zE29;
                    if (j38 != 0) {
                        j2 |= !zE29 ? 9007199254740992L : 4503599627370496L;
                    }
                } else {
                    i12 = 0;
                    z38 = false;
                }
            } else {
                j4 = 0;
                zE16 = false;
                iE3 = 0;
                i12 = 0;
                i13 = 0;
                zE17 = false;
                z38 = false;
                observableBoolean = null;
                yVarS5 = null;
                fVarY3 = null;
            }
            long j40 = j2 & 43980465111040L;
            androidx.recyclerview.widget.i1 i1VarB5 = (j40 == j4 || kVar == null) ? null : kVar.B5();
            long j41 = j2 & 46179488380928L;
            if (j41 != j4) {
                b2VarY4 = kVar != null ? kVar.Y4() : null;
                j18 = j2;
                ObservableBoolean observableBoolean21 = b2VarY4 != null ? b2VarY4.f42791l : null;
                R(11, observableBoolean21);
                zE18 = observableBoolean21 != null ? observableBoolean21.e() : false;
                if (j41 != j4) {
                    j3 |= zE18 ? 32768L : 16384L;
                }
            } else {
                j18 = j2;
                zE18 = false;
                b2VarY4 = null;
            }
            if ((j18 & 43980465111056L) != j4) {
                ObservableInt observableInt3 = kVar != null ? kVar.Y3 : null;
                z5 = zE18;
                R(4, observableInt3);
                iE4 = observableInt3 != null ? observableInt3.e() : 0;
                if ((j18 & 51738911516423L) != j4) {
                    if (kVar != null) {
                        o0VarT5 = kVar.t4();
                    } else {
                        o0VarT5 = null;
                    }
                    if (j40 != j4) {
                        if (o0VarT5 != null) {
                            jVarN4 = o0VarT5.n4();
                            bVarE5 = o0VarT5.e4();
                            p0Var3 = this.X;
                            if (p0Var3 == null) {
                                p0Var3 = new p0(0);
                                this.X = p0Var3;
                            }
                            p0Var3.a(o0VarT5);
                        } else {
                            observableBoolean = observableBoolean;
                            p0Var3 = null;
                            jVarN4 = null;
                            bVarE5 = null;
                        }
                        if (jVarN4 != null) {
                            dVarC = jVarN4.c();
                        } else {
                            dVarC = null;
                        }
                    } else {
                        iE4 = iE4;
                        observableBoolean = observableBoolean;
                        p0Var3 = null;
                        dVarC = null;
                        bVarE5 = null;
                    }
                    if ((j18 & 43980465111044L) != j4) {
                        if (o0VarT5 != null) {
                            observableBooleanK4 = o0VarT5.k4();
                        } else {
                            observableBooleanK4 = null;
                        }
                        p0Var2 = p0Var3;
                        R(2, observableBooleanK4);
                        zE21 = observableBooleanK4 != null ? observableBooleanK4.e() : false;
                        if ((j18 & 43997682729217L) != j4) {
                            if (o0VarT5 != null) {
                                fVarB4 = o0VarT5.b4();
                            } else {
                                fVarB4 = null;
                            }
                            z7 = zE21;
                            if (fVarB4 != null) {
                                ObservableBoolean observableBoolean22 = fVarB4.f42821g;
                                ObservableBoolean observableBoolean23 = fVarB4.f42823i;
                                boolean z47 = zE16;
                                observableInt2 = fVarB4.f42819e;
                                observableBoolean17 = observableBoolean22;
                                observableBoolean18 = observableBoolean23;
                                zE2 = z47;
                            } else {
                                zE2 = zE16;
                                observableBoolean17 = null;
                                observableBoolean18 = null;
                                observableInt2 = null;
                            }
                            j6 = j3;
                            R(8, observableBoolean17);
                            R(22, observableBoolean18);
                            R(25, observableInt2);
                            if (observableBoolean17 != null) {
                                zE26 = observableBoolean17.e();
                            } else {
                                zE26 = false;
                            }
                            if (observableBoolean18 != null) {
                                zE27 = observableBoolean18.e();
                            } else {
                                zE27 = false;
                            }
                            if (observableInt2 != null) {
                                iE6 = observableInt2.e();
                            } else {
                                iE6 = 0;
                            }
                            j34 = j18 & 43997644980224L;
                            if (j34 != j4) {
                                if (fVarB4 != null) {
                                    observableBoolean15 = fVarB4.f42822h;
                                } else {
                                    observableBoolean15 = null;
                                }
                                z42 = zE26;
                                R(34, observableBoolean15);
                                if (observableBoolean15 != null) {
                                    zE28 = observableBoolean15.e();
                                } else {
                                    zE28 = false;
                                }
                                if (j34 != j4) {
                                    if (zE28) {
                                        j35 = 2097152;
                                    } else {
                                        j35 = FileUtils.ONE_MB;
                                    }
                                    j6 |= j35;
                                }
                                frameLayout2 = this.M;
                                if (zE28) {
                                    dimension = frameLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp);
                                } else {
                                    dimension = frameLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                                }
                                z45 = zE27;
                                z44 = zE28;
                            } else {
                                z42 = zE26;
                                z45 = zE27;
                                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                                z44 = false;
                                observableBoolean15 = null;
                            }
                        } else {
                            z7 = zE21;
                            dVarC = dVarC;
                            zE2 = zE16;
                            j6 = j3;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z44 = false;
                            iE6 = 0;
                            z45 = false;
                            observableBoolean15 = null;
                            fVarB4 = null;
                            z42 = false;
                        }
                        if ((j18 & 45114337533954L) != j4) {
                            if (o0VarT5 != null) {
                                observableBooleanI5 = o0VarT5.i4();
                            } else {
                                observableBooleanI5 = null;
                            }
                            zE3 = z44;
                            R(13, observableBooleanI5);
                            if (observableBooleanI5 != null) {
                                zE22 = observableBooleanI5.e();
                            } else {
                                zE22 = false;
                            }
                            if ((j18 & 45079976747008L) != j4) {
                                if (zE22) {
                                    j33 = 140737488355328L;
                                } else {
                                    j33 = 70368744177664L;
                                }
                                j18 |= j33;
                            }
                            if ((j18 & 44014825906178L) != j4) {
                                if (zE22) {
                                    j32 = Long.MIN_VALUE;
                                } else {
                                    j32 = 4611686018427387904L;
                                }
                                j18 |= j32;
                            }
                            if ((j18 & 45114336485378L) != j4) {
                                if (zE22) {
                                    j31 = 512;
                                } else {
                                    j31 = 256;
                                }
                                j6 |= j31;
                            }
                            if ((j18 & 43980466167808L) != j4) {
                                if (zE22) {
                                    j30 = 2147483648L;
                                } else {
                                    j30 = FileUtils.ONE_GB;
                                }
                                j6 |= j30;
                            }
                        } else {
                            dimension = dimension;
                            zE3 = z44;
                            observableBooleanI5 = null;
                            zE22 = false;
                        }
                        j24 = j18 & 43980465176576L;
                        observableBoolean12 = observableBooleanI5;
                        if (j24 != j4) {
                            if (o0VarT5 != null) {
                                observableField2 = o0VarT5.s4;
                            } else {
                                observableField2 = null;
                            }
                            zE4 = zE22;
                            R(16, observableField2);
                            if (observableField2 != null) {
                                num = (Integer) observableField2.e();
                            } else {
                                num = null;
                            }
                            if (androidx.databinding.z.F(num) == 0) {
                                z46 = true;
                            } else {
                                z46 = false;
                            }
                            if (j24 != j4) {
                                if (z46) {
                                    j29 = 536870914;
                                } else {
                                    j29 = 268435457;
                                }
                                j6 |= j29;
                            }
                            frameLayout = this.E;
                            if (z46) {
                                dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                            } else {
                                dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                            if (z46) {
                                f6 = dimension3;
                                dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                            } else {
                                f6 = dimension3;
                                dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                            }
                        } else {
                            zE4 = zE22;
                            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        }
                        if ((j18 & 43980532219904L) != j4) {
                            if (o0VarT5 != null) {
                                observableBooleanD4 = o0VarT5.D4();
                            } else {
                                observableBooleanD4 = null;
                            }
                            f7 = dimension2;
                            R(26, observableBooleanD4);
                            zE23 = observableBooleanD4 != null ? observableBooleanD4.e() : false;
                            j25 = j18 & 48379048493056L;
                            if (j25 != j4) {
                                if (o0VarT5 != null) {
                                    observableBoolean16 = o0VarT5.O3;
                                } else {
                                    observableBoolean16 = null;
                                }
                                o0Var2 = o0VarT5;
                                R(29, observableBoolean16);
                                if (observableBoolean16 != null) {
                                    zE5 = observableBoolean16.e();
                                } else {
                                    zE5 = false;
                                }
                                if (j25 != j4) {
                                    if (zE5) {
                                        j28 = 8192;
                                    } else {
                                        j28 = 4096;
                                    }
                                    j6 |= j28;
                                }
                            } else {
                                o0Var2 = o0VarT5;
                                zE5 = false;
                            }
                            if ((j18 & 43981538852864L) != j4) {
                                if (o0Var2 != null) {
                                    nVarM4 = o0Var2.m4();
                                } else {
                                    nVarM4 = null;
                                }
                                R(30, nVarM4);
                            } else {
                                nVarM4 = null;
                            }
                            if ((j18 & 43989055045632L) != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanQ4 = o0Var2.q4();
                                } else {
                                    observableBooleanQ4 = null;
                                }
                                nVar3 = nVarM4;
                                R(33, observableBooleanQ4);
                                zE24 = observableBooleanQ4 != null ? observableBooleanQ4.e() : false;
                                if ((j18 & 43980481888256L) != j4) {
                                    if (o0Var2 != null) {
                                        aVarG4 = o0Var2.g4();
                                    } else {
                                        aVarG4 = null;
                                    }
                                    if (aVarG4 != null) {
                                        observableIntA = aVarG4.a();
                                    } else {
                                        observableIntA = null;
                                    }
                                    z43 = zE24;
                                    R(24, observableIntA);
                                    iE5 = observableIntA != null ? observableIntA.e() : 0;
                                    j26 = j18 & 46179490465280L;
                                    if (j26 != j4) {
                                        if (o0Var2 != null) {
                                            observableBooleanP5 = o0Var2.p4();
                                        } else {
                                            observableBooleanP5 = null;
                                        }
                                        R(41, observableBooleanP5);
                                        if (observableBooleanP5 != null) {
                                            zE25 = observableBooleanP5.e();
                                        } else {
                                            zE25 = false;
                                        }
                                        if (j26 != j4) {
                                            if (zE25) {
                                                j27 = 8388608;
                                            } else {
                                                j27 = 4194304;
                                            }
                                            j6 |= j27;
                                        }
                                        boolean z48 = zE23;
                                        observableBooleanP4 = observableBooleanP5;
                                        int i15 = iE6;
                                        z39 = zE25;
                                        j19 = j18;
                                        observableBoolean11 = observableBoolean15;
                                        fVar3 = fVarB4;
                                        i14 = i15;
                                        z41 = z45;
                                        z40 = z48;
                                    } else {
                                        iE5 = iE5;
                                        j19 = j18;
                                        observableBoolean11 = observableBoolean15;
                                        fVar3 = fVarB4;
                                        i14 = iE6;
                                        z41 = z45;
                                        z39 = false;
                                        z40 = zE23;
                                        observableBooleanP4 = null;
                                    }
                                } else {
                                    z43 = zE24;
                                }
                                j26 = j18 & 46179490465280L;
                                if (j26 != j4) {
                                    if (o0Var2 != null) {
                                        observableBooleanP5 = o0Var2.p4();
                                    } else {
                                        observableBooleanP5 = null;
                                    }
                                    R(41, observableBooleanP5);
                                    if (observableBooleanP5 != null) {
                                        zE25 = observableBooleanP5.e();
                                    } else {
                                        zE25 = false;
                                    }
                                    if (j26 != j4) {
                                        if (zE25) {
                                            j27 = 8388608;
                                        } else {
                                            j27 = 4194304;
                                        }
                                        j6 |= j27;
                                    }
                                    boolean z49 = zE23;
                                    observableBooleanP4 = observableBooleanP5;
                                    int i16 = iE6;
                                    z39 = zE25;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = i16;
                                    z41 = z45;
                                    z40 = z49;
                                } else {
                                    iE5 = iE5;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = iE6;
                                    z41 = z45;
                                    z39 = false;
                                    z40 = zE23;
                                    observableBooleanP4 = null;
                                }
                            } else {
                                nVar3 = nVarM4;
                            }
                            if ((j18 & 43980481888256L) != j4) {
                                if (o0Var2 != null) {
                                    aVarG4 = o0Var2.g4();
                                } else {
                                    aVarG4 = null;
                                }
                                if (aVarG4 != null) {
                                    observableIntA = aVarG4.a();
                                } else {
                                    observableIntA = null;
                                }
                                z43 = zE24;
                                R(24, observableIntA);
                                if (observableIntA != null) {
                                }
                                j26 = j18 & 46179490465280L;
                                if (j26 != j4) {
                                    if (o0Var2 != null) {
                                        observableBooleanP5 = o0Var2.p4();
                                    } else {
                                        observableBooleanP5 = null;
                                    }
                                    R(41, observableBooleanP5);
                                    if (observableBooleanP5 != null) {
                                        zE25 = observableBooleanP5.e();
                                    } else {
                                        zE25 = false;
                                    }
                                    if (j26 != j4) {
                                        if (zE25) {
                                            j27 = 8388608;
                                        } else {
                                            j27 = 4194304;
                                        }
                                        j6 |= j27;
                                    }
                                    boolean z410 = zE23;
                                    observableBooleanP4 = observableBooleanP5;
                                    int i17 = iE6;
                                    z39 = zE25;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = i17;
                                    z41 = z45;
                                    z40 = z410;
                                } else {
                                    iE5 = iE5;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = iE6;
                                    z41 = z45;
                                    z39 = false;
                                    z40 = zE23;
                                    observableBooleanP4 = null;
                                }
                            } else {
                                z43 = zE24;
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z411 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i18 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i18;
                                z41 = z45;
                                z40 = z411;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            f7 = dimension2;
                        }
                        j25 = j18 & 48379048493056L;
                        if (j25 != j4) {
                            if (o0VarT5 != null) {
                                observableBoolean16 = o0VarT5.O3;
                            } else {
                                observableBoolean16 = null;
                            }
                            o0Var2 = o0VarT5;
                            R(29, observableBoolean16);
                            if (observableBoolean16 != null) {
                                zE5 = observableBoolean16.e();
                            } else {
                                zE5 = false;
                            }
                            if (j25 != j4) {
                                if (zE5) {
                                    j28 = 8192;
                                } else {
                                    j28 = 4096;
                                }
                                j6 |= j28;
                            }
                        } else {
                            o0Var2 = o0VarT5;
                            zE5 = false;
                        }
                        if ((j18 & 43981538852864L) != j4) {
                            if (o0Var2 != null) {
                                nVarM4 = o0Var2.m4();
                            } else {
                                nVarM4 = null;
                            }
                            R(30, nVarM4);
                        } else {
                            nVarM4 = null;
                        }
                        if ((j18 & 43989055045632L) != j4) {
                            if (o0Var2 != null) {
                                observableBooleanQ4 = o0Var2.q4();
                            } else {
                                observableBooleanQ4 = null;
                            }
                            nVar3 = nVarM4;
                            R(33, observableBooleanQ4);
                            if (observableBooleanQ4 != null) {
                            }
                            if ((j18 & 43980481888256L) != j4) {
                                if (o0Var2 != null) {
                                    aVarG4 = o0Var2.g4();
                                } else {
                                    aVarG4 = null;
                                }
                                if (aVarG4 != null) {
                                    observableIntA = aVarG4.a();
                                } else {
                                    observableIntA = null;
                                }
                                z43 = zE24;
                                R(24, observableIntA);
                                if (observableIntA != null) {
                                }
                                j26 = j18 & 46179490465280L;
                                if (j26 != j4) {
                                    if (o0Var2 != null) {
                                        observableBooleanP5 = o0Var2.p4();
                                    } else {
                                        observableBooleanP5 = null;
                                    }
                                    R(41, observableBooleanP5);
                                    if (observableBooleanP5 != null) {
                                        zE25 = observableBooleanP5.e();
                                    } else {
                                        zE25 = false;
                                    }
                                    if (j26 != j4) {
                                        if (zE25) {
                                            j27 = 8388608;
                                        } else {
                                            j27 = 4194304;
                                        }
                                        j6 |= j27;
                                    }
                                    boolean z412 = zE23;
                                    observableBooleanP4 = observableBooleanP5;
                                    int i19 = iE6;
                                    z39 = zE25;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = i19;
                                    z41 = z45;
                                    z40 = z412;
                                } else {
                                    iE5 = iE5;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = iE6;
                                    z41 = z45;
                                    z39 = false;
                                    z40 = zE23;
                                    observableBooleanP4 = null;
                                }
                            } else {
                                z43 = zE24;
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z413 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i110 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i110;
                                z41 = z45;
                                z40 = z413;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            nVar3 = nVarM4;
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z414 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i111 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i111;
                                z41 = z45;
                                z40 = z414;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z415 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i112 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i112;
                            z41 = z45;
                            z40 = z415;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        p0Var2 = p0Var3;
                    }
                    if ((j18 & 43997682729217L) != j4) {
                        if (o0VarT5 != null) {
                            fVarB4 = o0VarT5.b4();
                        } else {
                            fVarB4 = null;
                        }
                        z7 = zE21;
                        if (fVarB4 != null) {
                            ObservableBoolean observableBoolean24 = fVarB4.f42821g;
                            ObservableBoolean observableBoolean25 = fVarB4.f42823i;
                            boolean z416 = zE16;
                            observableInt2 = fVarB4.f42819e;
                            observableBoolean17 = observableBoolean24;
                            observableBoolean18 = observableBoolean25;
                            zE2 = z416;
                        } else {
                            zE2 = zE16;
                            observableBoolean17 = null;
                            observableBoolean18 = null;
                            observableInt2 = null;
                        }
                        j6 = j3;
                        R(8, observableBoolean17);
                        R(22, observableBoolean18);
                        R(25, observableInt2);
                        if (observableBoolean17 != null) {
                            zE26 = observableBoolean17.e();
                        } else {
                            zE26 = false;
                        }
                        if (observableBoolean18 != null) {
                            zE27 = observableBoolean18.e();
                        } else {
                            zE27 = false;
                        }
                        if (observableInt2 != null) {
                            iE6 = observableInt2.e();
                        } else {
                            iE6 = 0;
                        }
                        j34 = j18 & 43997644980224L;
                        if (j34 != j4) {
                            if (fVarB4 != null) {
                                observableBoolean15 = fVarB4.f42822h;
                            } else {
                                observableBoolean15 = null;
                            }
                            z42 = zE26;
                            R(34, observableBoolean15);
                            if (observableBoolean15 != null) {
                                zE28 = observableBoolean15.e();
                            } else {
                                zE28 = false;
                            }
                            if (j34 != j4) {
                                if (zE28) {
                                    j35 = 2097152;
                                } else {
                                    j35 = FileUtils.ONE_MB;
                                }
                                j6 |= j35;
                            }
                            frameLayout2 = this.M;
                            if (zE28) {
                                dimension = frameLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp);
                            } else {
                                dimension = frameLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                            }
                            z45 = zE27;
                            z44 = zE28;
                        } else {
                            z42 = zE26;
                            z45 = zE27;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z44 = false;
                            observableBoolean15 = null;
                        }
                    } else {
                        z7 = zE21;
                        dVarC = dVarC;
                        zE2 = zE16;
                        j6 = j3;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z44 = false;
                        iE6 = 0;
                        z45 = false;
                        observableBoolean15 = null;
                        fVarB4 = null;
                        z42 = false;
                    }
                    if ((j18 & 45114337533954L) != j4) {
                        if (o0VarT5 != null) {
                            observableBooleanI5 = o0VarT5.i4();
                        } else {
                            observableBooleanI5 = null;
                        }
                        zE3 = z44;
                        R(13, observableBooleanI5);
                        if (observableBooleanI5 != null) {
                            zE22 = observableBooleanI5.e();
                        } else {
                            zE22 = false;
                        }
                        if ((j18 & 45079976747008L) != j4) {
                            if (zE22) {
                                j33 = 140737488355328L;
                            } else {
                                j33 = 70368744177664L;
                            }
                            j18 |= j33;
                        }
                        if ((j18 & 44014825906178L) != j4) {
                            if (zE22) {
                                j32 = Long.MIN_VALUE;
                            } else {
                                j32 = 4611686018427387904L;
                            }
                            j18 |= j32;
                        }
                        if ((j18 & 45114336485378L) != j4) {
                            if (zE22) {
                                j31 = 512;
                            } else {
                                j31 = 256;
                            }
                            j6 |= j31;
                        }
                        if ((j18 & 43980466167808L) != j4) {
                            if (zE22) {
                                j30 = 2147483648L;
                            } else {
                                j30 = FileUtils.ONE_GB;
                            }
                            j6 |= j30;
                        }
                    } else {
                        dimension = dimension;
                        zE3 = z44;
                        observableBooleanI5 = null;
                        zE22 = false;
                    }
                    j24 = j18 & 43980465176576L;
                    observableBoolean12 = observableBooleanI5;
                    if (j24 != j4) {
                        if (o0VarT5 != null) {
                            observableField2 = o0VarT5.s4;
                        } else {
                            observableField2 = null;
                        }
                        zE4 = zE22;
                        R(16, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z46 = true;
                        } else {
                            z46 = false;
                        }
                        if (j24 != j4) {
                            if (z46) {
                                j29 = 536870914;
                            } else {
                                j29 = 268435457;
                            }
                            j6 |= j29;
                        }
                        frameLayout = this.E;
                        if (z46) {
                            dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                        } else {
                            dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        if (z46) {
                            f6 = dimension3;
                            dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                        } else {
                            f6 = dimension3;
                            dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                    } else {
                        zE4 = zE22;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j18 & 43980532219904L) != j4) {
                        if (o0VarT5 != null) {
                            observableBooleanD4 = o0VarT5.D4();
                        } else {
                            observableBooleanD4 = null;
                        }
                        f7 = dimension2;
                        R(26, observableBooleanD4);
                        if (observableBooleanD4 != null) {
                        }
                        j25 = j18 & 48379048493056L;
                        if (j25 != j4) {
                            if (o0VarT5 != null) {
                                observableBoolean16 = o0VarT5.O3;
                            } else {
                                observableBoolean16 = null;
                            }
                            o0Var2 = o0VarT5;
                            R(29, observableBoolean16);
                            if (observableBoolean16 != null) {
                                zE5 = observableBoolean16.e();
                            } else {
                                zE5 = false;
                            }
                            if (j25 != j4) {
                                if (zE5) {
                                    j28 = 8192;
                                } else {
                                    j28 = 4096;
                                }
                                j6 |= j28;
                            }
                        } else {
                            o0Var2 = o0VarT5;
                            zE5 = false;
                        }
                        if ((j18 & 43981538852864L) != j4) {
                            if (o0Var2 != null) {
                                nVarM4 = o0Var2.m4();
                            } else {
                                nVarM4 = null;
                            }
                            R(30, nVarM4);
                        } else {
                            nVarM4 = null;
                        }
                        if ((j18 & 43989055045632L) != j4) {
                            if (o0Var2 != null) {
                                observableBooleanQ4 = o0Var2.q4();
                            } else {
                                observableBooleanQ4 = null;
                            }
                            nVar3 = nVarM4;
                            R(33, observableBooleanQ4);
                            if (observableBooleanQ4 != null) {
                            }
                            if ((j18 & 43980481888256L) != j4) {
                                if (o0Var2 != null) {
                                    aVarG4 = o0Var2.g4();
                                } else {
                                    aVarG4 = null;
                                }
                                if (aVarG4 != null) {
                                    observableIntA = aVarG4.a();
                                } else {
                                    observableIntA = null;
                                }
                                z43 = zE24;
                                R(24, observableIntA);
                                if (observableIntA != null) {
                                }
                                j26 = j18 & 46179490465280L;
                                if (j26 != j4) {
                                    if (o0Var2 != null) {
                                        observableBooleanP5 = o0Var2.p4();
                                    } else {
                                        observableBooleanP5 = null;
                                    }
                                    R(41, observableBooleanP5);
                                    if (observableBooleanP5 != null) {
                                        zE25 = observableBooleanP5.e();
                                    } else {
                                        zE25 = false;
                                    }
                                    if (j26 != j4) {
                                        if (zE25) {
                                            j27 = 8388608;
                                        } else {
                                            j27 = 4194304;
                                        }
                                        j6 |= j27;
                                    }
                                    boolean z417 = zE23;
                                    observableBooleanP4 = observableBooleanP5;
                                    int i113 = iE6;
                                    z39 = zE25;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = i113;
                                    z41 = z45;
                                    z40 = z417;
                                } else {
                                    iE5 = iE5;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = iE6;
                                    z41 = z45;
                                    z39 = false;
                                    z40 = zE23;
                                    observableBooleanP4 = null;
                                }
                            } else {
                                z43 = zE24;
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z418 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i114 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i114;
                                z41 = z45;
                                z40 = z418;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            nVar3 = nVarM4;
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z419 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i115 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i115;
                                z41 = z45;
                                z40 = z419;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z4110 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i116 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i116;
                            z41 = z45;
                            z40 = z4110;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        f7 = dimension2;
                    }
                    j25 = j18 & 48379048493056L;
                    if (j25 != j4) {
                        if (o0VarT5 != null) {
                            observableBoolean16 = o0VarT5.O3;
                        } else {
                            observableBoolean16 = null;
                        }
                        o0Var2 = o0VarT5;
                        R(29, observableBoolean16);
                        if (observableBoolean16 != null) {
                            zE5 = observableBoolean16.e();
                        } else {
                            zE5 = false;
                        }
                        if (j25 != j4) {
                            if (zE5) {
                                j28 = 8192;
                            } else {
                                j28 = 4096;
                            }
                            j6 |= j28;
                        }
                    } else {
                        o0Var2 = o0VarT5;
                        zE5 = false;
                    }
                    if ((j18 & 43981538852864L) != j4) {
                        if (o0Var2 != null) {
                            nVarM4 = o0Var2.m4();
                        } else {
                            nVarM4 = null;
                        }
                        R(30, nVarM4);
                    } else {
                        nVarM4 = null;
                    }
                    if ((j18 & 43989055045632L) != j4) {
                        if (o0Var2 != null) {
                            observableBooleanQ4 = o0Var2.q4();
                        } else {
                            observableBooleanQ4 = null;
                        }
                        nVar3 = nVarM4;
                        R(33, observableBooleanQ4);
                        if (observableBooleanQ4 != null) {
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z4111 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i117 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i117;
                                z41 = z45;
                                z40 = z4111;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z4112 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i118 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i118;
                            z41 = z45;
                            z40 = z4112;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        nVar3 = nVarM4;
                    }
                    if ((j18 & 43980481888256L) != j4) {
                        if (o0Var2 != null) {
                            aVarG4 = o0Var2.g4();
                        } else {
                            aVarG4 = null;
                        }
                        if (aVarG4 != null) {
                            observableIntA = aVarG4.a();
                        } else {
                            observableIntA = null;
                        }
                        z43 = zE24;
                        R(24, observableIntA);
                        if (observableIntA != null) {
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z4113 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i119 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i119;
                            z41 = z45;
                            z40 = z4113;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        z43 = zE24;
                    }
                    j26 = j18 & 46179490465280L;
                    if (j26 != j4) {
                        if (o0Var2 != null) {
                            observableBooleanP5 = o0Var2.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        R(41, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE25 = observableBooleanP5.e();
                        } else {
                            zE25 = false;
                        }
                        if (j26 != j4) {
                            if (zE25) {
                                j27 = 8388608;
                            } else {
                                j27 = 4194304;
                            }
                            j6 |= j27;
                        }
                        boolean z4114 = zE23;
                        observableBooleanP4 = observableBooleanP5;
                        int i1110 = iE6;
                        z39 = zE25;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = i1110;
                        z41 = z45;
                        z40 = z4114;
                    } else {
                        iE5 = iE5;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = iE6;
                        z41 = z45;
                        z39 = false;
                        z40 = zE23;
                        observableBooleanP4 = null;
                    }
                } else {
                    iE4 = iE4;
                    observableBoolean = observableBoolean;
                    zE2 = zE16;
                    j6 = j3;
                    j19 = j18;
                    observableBooleanP4 = null;
                    z39 = false;
                    z40 = false;
                    i14 = 0;
                    z41 = false;
                    observableBoolean11 = null;
                    fVar3 = null;
                    bVarE5 = null;
                    p0Var2 = null;
                    z7 = false;
                    dVarC = null;
                    z42 = false;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    zE3 = false;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    observableBoolean12 = null;
                    zE4 = false;
                    f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    zE5 = false;
                    o0Var2 = null;
                    nVar3 = null;
                    z43 = false;
                    iE5 = 0;
                }
                j20 = j19 & 44392781971456L;
                if (j20 != j4) {
                    if (kVar != null) {
                        cVarF5 = kVar.f4();
                    } else {
                        cVarF5 = null;
                    }
                    if (cVarF5 != null) {
                        ObservableBoolean observableBoolean26 = cVarF5.n;
                        observableField = cVarF5.f41651i;
                        observableBoolean14 = observableBoolean26;
                    } else {
                        observableField = null;
                        observableBoolean14 = null;
                    }
                    R(37, observableBoolean14);
                    R(38, observableField);
                    if (observableBoolean14 != null) {
                        zE19 = observableBoolean14.e();
                    } else {
                        zE19 = false;
                    }
                    if (j20 != j4) {
                        if (zE19) {
                            j23 = 2048;
                        } else {
                            j23 = FileUtils.ONE_KB;
                        }
                        j6 |= j23;
                    }
                    if (observableField != null) {
                        f8 = (Float) observableField.e();
                    } else {
                        f8 = null;
                    }
                    fD = androidx.databinding.z.D(f8);
                    cVar2 = cVarF5;
                } else {
                    j19 = j19;
                    cVar2 = null;
                    zE19 = false;
                    fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                j21 = j19 & 44049184620672L;
                if (j21 != j4) {
                    if (kVar != null) {
                        iVarL5 = kVar.L4();
                    } else {
                        iVarL5 = null;
                    }
                    if (iVarL5 != null) {
                        observableBoolean13 = iVarL5.w;
                    } else {
                        observableBoolean13 = null;
                    }
                    iVarL4 = iVarL5;
                    R(36, observableBoolean13);
                    if (observableBoolean13 != null) {
                        zE20 = observableBoolean13.e();
                    } else {
                        zE20 = false;
                    }
                    if (j21 != j4) {
                        if (zE20) {
                            j22 = 576460752303423488L;
                        } else {
                            j22 = 288230376151711744L;
                        }
                        j19 |= j22;
                    }
                    boolean z50 = z43;
                    observableBooleanI4 = observableBoolean12;
                    z10 = z50;
                    i7 = i13;
                    fVar = fVar3;
                    dVar = dVarC;
                    nVar = nVar3;
                    zE = z39;
                    z8 = zE17;
                    fVar2 = fVarY3;
                    i3 = iE4;
                    f5 = f7;
                    f2 = fD;
                    bVarE4 = bVarE5;
                    j5 = j19;
                    yVar = yVarS5;
                    i1Var = i1VarB5;
                    z2 = z42;
                    i6 = i12;
                    i5 = i14;
                    b2Var = b2VarY4;
                    z3 = z41;
                    z = z40;
                    p0Var = p0Var2;
                    f3 = dimension;
                    z9 = z38;
                    z4 = zE20;
                    i2 = iE3;
                    i4 = iE5;
                    o0VarT4 = o0Var2;
                    f4 = f6;
                    observableBoolean2 = observableBoolean11;
                    z6 = zE19;
                    cVar = cVar2;
                } else {
                    in.swiggy.android.discovery.backToTop.c cVar3 = cVar2;
                    boolean z51 = z43;
                    observableBooleanI4 = observableBoolean12;
                    z10 = z51;
                    i2 = iE3;
                    i7 = i13;
                    fVar = fVar3;
                    dVar = dVarC;
                    nVar = nVar3;
                    i4 = iE5;
                    iVarL4 = null;
                    zE = z39;
                    z8 = zE17;
                    fVar2 = fVarY3;
                    i3 = iE4;
                    f5 = f7;
                    o0VarT4 = o0Var2;
                    f2 = fD;
                    bVarE4 = bVarE5;
                    f4 = f6;
                    j5 = j19;
                    yVar = yVarS5;
                    i1Var = i1VarB5;
                    observableBoolean2 = observableBoolean11;
                    z2 = z42;
                    z6 = zE19;
                    i6 = i12;
                    cVar = cVar3;
                    i5 = i14;
                    b2Var = b2VarY4;
                    z3 = z41;
                    z = z40;
                    p0Var = p0Var2;
                    f3 = dimension;
                    z9 = z38;
                    z4 = false;
                }
            } else {
                z5 = zE18;
            }
            if ((j18 & 51738911516423L) != j4) {
                if (kVar != null) {
                    o0VarT5 = kVar.t4();
                } else {
                    o0VarT5 = null;
                }
                if (j40 != j4) {
                    if (o0VarT5 != null) {
                        jVarN4 = o0VarT5.n4();
                        bVarE5 = o0VarT5.e4();
                        p0Var3 = this.X;
                        if (p0Var3 == null) {
                            p0Var3 = new p0(0);
                            this.X = p0Var3;
                        }
                        p0Var3.a(o0VarT5);
                    } else {
                        observableBoolean = observableBoolean;
                        p0Var3 = null;
                        jVarN4 = null;
                        bVarE5 = null;
                    }
                    if (jVarN4 != null) {
                        dVarC = jVarN4.c();
                    } else {
                        dVarC = null;
                    }
                } else {
                    iE4 = iE4;
                    observableBoolean = observableBoolean;
                    p0Var3 = null;
                    dVarC = null;
                    bVarE5 = null;
                }
                if ((j18 & 43980465111044L) != j4) {
                    if (o0VarT5 != null) {
                        observableBooleanK4 = o0VarT5.k4();
                    } else {
                        observableBooleanK4 = null;
                    }
                    p0Var2 = p0Var3;
                    R(2, observableBooleanK4);
                    if (observableBooleanK4 != null) {
                    }
                    if ((j18 & 43997682729217L) != j4) {
                        if (o0VarT5 != null) {
                            fVarB4 = o0VarT5.b4();
                        } else {
                            fVarB4 = null;
                        }
                        z7 = zE21;
                        if (fVarB4 != null) {
                            ObservableBoolean observableBoolean27 = fVarB4.f42821g;
                            ObservableBoolean observableBoolean28 = fVarB4.f42823i;
                            boolean z4115 = zE16;
                            observableInt2 = fVarB4.f42819e;
                            observableBoolean17 = observableBoolean27;
                            observableBoolean18 = observableBoolean28;
                            zE2 = z4115;
                        } else {
                            zE2 = zE16;
                            observableBoolean17 = null;
                            observableBoolean18 = null;
                            observableInt2 = null;
                        }
                        j6 = j3;
                        R(8, observableBoolean17);
                        R(22, observableBoolean18);
                        R(25, observableInt2);
                        if (observableBoolean17 != null) {
                            zE26 = observableBoolean17.e();
                        } else {
                            zE26 = false;
                        }
                        if (observableBoolean18 != null) {
                            zE27 = observableBoolean18.e();
                        } else {
                            zE27 = false;
                        }
                        if (observableInt2 != null) {
                            iE6 = observableInt2.e();
                        } else {
                            iE6 = 0;
                        }
                        j34 = j18 & 43997644980224L;
                        if (j34 != j4) {
                            if (fVarB4 != null) {
                                observableBoolean15 = fVarB4.f42822h;
                            } else {
                                observableBoolean15 = null;
                            }
                            z42 = zE26;
                            R(34, observableBoolean15);
                            if (observableBoolean15 != null) {
                                zE28 = observableBoolean15.e();
                            } else {
                                zE28 = false;
                            }
                            if (j34 != j4) {
                                if (zE28) {
                                    j35 = 2097152;
                                } else {
                                    j35 = FileUtils.ONE_MB;
                                }
                                j6 |= j35;
                            }
                            frameLayout2 = this.M;
                            if (zE28) {
                                dimension = frameLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp);
                            } else {
                                dimension = frameLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                            }
                            z45 = zE27;
                            z44 = zE28;
                        } else {
                            z42 = zE26;
                            z45 = zE27;
                            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            z44 = false;
                            observableBoolean15 = null;
                        }
                    } else {
                        z7 = zE21;
                        dVarC = dVarC;
                        zE2 = zE16;
                        j6 = j3;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z44 = false;
                        iE6 = 0;
                        z45 = false;
                        observableBoolean15 = null;
                        fVarB4 = null;
                        z42 = false;
                    }
                    if ((j18 & 45114337533954L) != j4) {
                        if (o0VarT5 != null) {
                            observableBooleanI5 = o0VarT5.i4();
                        } else {
                            observableBooleanI5 = null;
                        }
                        zE3 = z44;
                        R(13, observableBooleanI5);
                        if (observableBooleanI5 != null) {
                            zE22 = observableBooleanI5.e();
                        } else {
                            zE22 = false;
                        }
                        if ((j18 & 45079976747008L) != j4) {
                            if (zE22) {
                                j33 = 140737488355328L;
                            } else {
                                j33 = 70368744177664L;
                            }
                            j18 |= j33;
                        }
                        if ((j18 & 44014825906178L) != j4) {
                            if (zE22) {
                                j32 = Long.MIN_VALUE;
                            } else {
                                j32 = 4611686018427387904L;
                            }
                            j18 |= j32;
                        }
                        if ((j18 & 45114336485378L) != j4) {
                            if (zE22) {
                                j31 = 512;
                            } else {
                                j31 = 256;
                            }
                            j6 |= j31;
                        }
                        if ((j18 & 43980466167808L) != j4) {
                            if (zE22) {
                                j30 = 2147483648L;
                            } else {
                                j30 = FileUtils.ONE_GB;
                            }
                            j6 |= j30;
                        }
                    } else {
                        dimension = dimension;
                        zE3 = z44;
                        observableBooleanI5 = null;
                        zE22 = false;
                    }
                    j24 = j18 & 43980465176576L;
                    observableBoolean12 = observableBooleanI5;
                    if (j24 != j4) {
                        if (o0VarT5 != null) {
                            observableField2 = o0VarT5.s4;
                        } else {
                            observableField2 = null;
                        }
                        zE4 = zE22;
                        R(16, observableField2);
                        if (observableField2 != null) {
                            num = (Integer) observableField2.e();
                        } else {
                            num = null;
                        }
                        if (androidx.databinding.z.F(num) == 0) {
                            z46 = true;
                        } else {
                            z46 = false;
                        }
                        if (j24 != j4) {
                            if (z46) {
                                j29 = 536870914;
                            } else {
                                j29 = 268435457;
                            }
                            j6 |= j29;
                        }
                        frameLayout = this.E;
                        if (z46) {
                            dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                        } else {
                            dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                        if (z46) {
                            f6 = dimension3;
                            dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                        } else {
                            f6 = dimension3;
                            dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                        }
                    } else {
                        zE4 = zE22;
                        dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    }
                    if ((j18 & 43980532219904L) != j4) {
                        if (o0VarT5 != null) {
                            observableBooleanD4 = o0VarT5.D4();
                        } else {
                            observableBooleanD4 = null;
                        }
                        f7 = dimension2;
                        R(26, observableBooleanD4);
                        if (observableBooleanD4 != null) {
                        }
                        j25 = j18 & 48379048493056L;
                        if (j25 != j4) {
                            if (o0VarT5 != null) {
                                observableBoolean16 = o0VarT5.O3;
                            } else {
                                observableBoolean16 = null;
                            }
                            o0Var2 = o0VarT5;
                            R(29, observableBoolean16);
                            if (observableBoolean16 != null) {
                                zE5 = observableBoolean16.e();
                            } else {
                                zE5 = false;
                            }
                            if (j25 != j4) {
                                if (zE5) {
                                    j28 = 8192;
                                } else {
                                    j28 = 4096;
                                }
                                j6 |= j28;
                            }
                        } else {
                            o0Var2 = o0VarT5;
                            zE5 = false;
                        }
                        if ((j18 & 43981538852864L) != j4) {
                            if (o0Var2 != null) {
                                nVarM4 = o0Var2.m4();
                            } else {
                                nVarM4 = null;
                            }
                            R(30, nVarM4);
                        } else {
                            nVarM4 = null;
                        }
                        if ((j18 & 43989055045632L) != j4) {
                            if (o0Var2 != null) {
                                observableBooleanQ4 = o0Var2.q4();
                            } else {
                                observableBooleanQ4 = null;
                            }
                            nVar3 = nVarM4;
                            R(33, observableBooleanQ4);
                            if (observableBooleanQ4 != null) {
                            }
                            if ((j18 & 43980481888256L) != j4) {
                                if (o0Var2 != null) {
                                    aVarG4 = o0Var2.g4();
                                } else {
                                    aVarG4 = null;
                                }
                                if (aVarG4 != null) {
                                    observableIntA = aVarG4.a();
                                } else {
                                    observableIntA = null;
                                }
                                z43 = zE24;
                                R(24, observableIntA);
                                if (observableIntA != null) {
                                }
                                j26 = j18 & 46179490465280L;
                                if (j26 != j4) {
                                    if (o0Var2 != null) {
                                        observableBooleanP5 = o0Var2.p4();
                                    } else {
                                        observableBooleanP5 = null;
                                    }
                                    R(41, observableBooleanP5);
                                    if (observableBooleanP5 != null) {
                                        zE25 = observableBooleanP5.e();
                                    } else {
                                        zE25 = false;
                                    }
                                    if (j26 != j4) {
                                        if (zE25) {
                                            j27 = 8388608;
                                        } else {
                                            j27 = 4194304;
                                        }
                                        j6 |= j27;
                                    }
                                    boolean z4116 = zE23;
                                    observableBooleanP4 = observableBooleanP5;
                                    int i1111 = iE6;
                                    z39 = zE25;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = i1111;
                                    z41 = z45;
                                    z40 = z4116;
                                } else {
                                    iE5 = iE5;
                                    j19 = j18;
                                    observableBoolean11 = observableBoolean15;
                                    fVar3 = fVarB4;
                                    i14 = iE6;
                                    z41 = z45;
                                    z39 = false;
                                    z40 = zE23;
                                    observableBooleanP4 = null;
                                }
                            } else {
                                z43 = zE24;
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z4117 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i1112 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i1112;
                                z41 = z45;
                                z40 = z4117;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            nVar3 = nVarM4;
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z4118 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i1113 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i1113;
                                z41 = z45;
                                z40 = z4118;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z4119 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i1114 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i1114;
                            z41 = z45;
                            z40 = z4119;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        f7 = dimension2;
                    }
                    j25 = j18 & 48379048493056L;
                    if (j25 != j4) {
                        if (o0VarT5 != null) {
                            observableBoolean16 = o0VarT5.O3;
                        } else {
                            observableBoolean16 = null;
                        }
                        o0Var2 = o0VarT5;
                        R(29, observableBoolean16);
                        if (observableBoolean16 != null) {
                            zE5 = observableBoolean16.e();
                        } else {
                            zE5 = false;
                        }
                        if (j25 != j4) {
                            if (zE5) {
                                j28 = 8192;
                            } else {
                                j28 = 4096;
                            }
                            j6 |= j28;
                        }
                    } else {
                        o0Var2 = o0VarT5;
                        zE5 = false;
                    }
                    if ((j18 & 43981538852864L) != j4) {
                        if (o0Var2 != null) {
                            nVarM4 = o0Var2.m4();
                        } else {
                            nVarM4 = null;
                        }
                        R(30, nVarM4);
                    } else {
                        nVarM4 = null;
                    }
                    if ((j18 & 43989055045632L) != j4) {
                        if (o0Var2 != null) {
                            observableBooleanQ4 = o0Var2.q4();
                        } else {
                            observableBooleanQ4 = null;
                        }
                        nVar3 = nVarM4;
                        R(33, observableBooleanQ4);
                        if (observableBooleanQ4 != null) {
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z41110 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i1115 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i1115;
                                z41 = z45;
                                z40 = z41110;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z41111 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i1116 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i1116;
                            z41 = z45;
                            z40 = z41111;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        nVar3 = nVarM4;
                    }
                    if ((j18 & 43980481888256L) != j4) {
                        if (o0Var2 != null) {
                            aVarG4 = o0Var2.g4();
                        } else {
                            aVarG4 = null;
                        }
                        if (aVarG4 != null) {
                            observableIntA = aVarG4.a();
                        } else {
                            observableIntA = null;
                        }
                        z43 = zE24;
                        R(24, observableIntA);
                        if (observableIntA != null) {
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z41112 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i1117 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i1117;
                            z41 = z45;
                            z40 = z41112;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        z43 = zE24;
                    }
                    j26 = j18 & 46179490465280L;
                    if (j26 != j4) {
                        if (o0Var2 != null) {
                            observableBooleanP5 = o0Var2.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        R(41, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE25 = observableBooleanP5.e();
                        } else {
                            zE25 = false;
                        }
                        if (j26 != j4) {
                            if (zE25) {
                                j27 = 8388608;
                            } else {
                                j27 = 4194304;
                            }
                            j6 |= j27;
                        }
                        boolean z41113 = zE23;
                        observableBooleanP4 = observableBooleanP5;
                        int i1118 = iE6;
                        z39 = zE25;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = i1118;
                        z41 = z45;
                        z40 = z41113;
                    } else {
                        iE5 = iE5;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = iE6;
                        z41 = z45;
                        z39 = false;
                        z40 = zE23;
                        observableBooleanP4 = null;
                    }
                } else {
                    p0Var2 = p0Var3;
                }
                if ((j18 & 43997682729217L) != j4) {
                    if (o0VarT5 != null) {
                        fVarB4 = o0VarT5.b4();
                    } else {
                        fVarB4 = null;
                    }
                    z7 = zE21;
                    if (fVarB4 != null) {
                        ObservableBoolean observableBoolean29 = fVarB4.f42821g;
                        ObservableBoolean observableBoolean210 = fVarB4.f42823i;
                        boolean z41114 = zE16;
                        observableInt2 = fVarB4.f42819e;
                        observableBoolean17 = observableBoolean29;
                        observableBoolean18 = observableBoolean210;
                        zE2 = z41114;
                    } else {
                        zE2 = zE16;
                        observableBoolean17 = null;
                        observableBoolean18 = null;
                        observableInt2 = null;
                    }
                    j6 = j3;
                    R(8, observableBoolean17);
                    R(22, observableBoolean18);
                    R(25, observableInt2);
                    if (observableBoolean17 != null) {
                        zE26 = observableBoolean17.e();
                    } else {
                        zE26 = false;
                    }
                    if (observableBoolean18 != null) {
                        zE27 = observableBoolean18.e();
                    } else {
                        zE27 = false;
                    }
                    if (observableInt2 != null) {
                        iE6 = observableInt2.e();
                    } else {
                        iE6 = 0;
                    }
                    j34 = j18 & 43997644980224L;
                    if (j34 != j4) {
                        if (fVarB4 != null) {
                            observableBoolean15 = fVarB4.f42822h;
                        } else {
                            observableBoolean15 = null;
                        }
                        z42 = zE26;
                        R(34, observableBoolean15);
                        if (observableBoolean15 != null) {
                            zE28 = observableBoolean15.e();
                        } else {
                            zE28 = false;
                        }
                        if (j34 != j4) {
                            if (zE28) {
                                j35 = 2097152;
                            } else {
                                j35 = FileUtils.ONE_MB;
                            }
                            j6 |= j35;
                        }
                        frameLayout2 = this.M;
                        if (zE28) {
                            dimension = frameLayout2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp);
                        } else {
                            dimension = frameLayout2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_90dp);
                        }
                        z45 = zE27;
                        z44 = zE28;
                    } else {
                        z42 = zE26;
                        z45 = zE27;
                        dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                        z44 = false;
                        observableBoolean15 = null;
                    }
                } else {
                    z7 = zE21;
                    dVarC = dVarC;
                    zE2 = zE16;
                    j6 = j3;
                    dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    z44 = false;
                    iE6 = 0;
                    z45 = false;
                    observableBoolean15 = null;
                    fVarB4 = null;
                    z42 = false;
                }
                if ((j18 & 45114337533954L) != j4) {
                    if (o0VarT5 != null) {
                        observableBooleanI5 = o0VarT5.i4();
                    } else {
                        observableBooleanI5 = null;
                    }
                    zE3 = z44;
                    R(13, observableBooleanI5);
                    if (observableBooleanI5 != null) {
                        zE22 = observableBooleanI5.e();
                    } else {
                        zE22 = false;
                    }
                    if ((j18 & 45079976747008L) != j4) {
                        if (zE22) {
                            j33 = 140737488355328L;
                        } else {
                            j33 = 70368744177664L;
                        }
                        j18 |= j33;
                    }
                    if ((j18 & 44014825906178L) != j4) {
                        if (zE22) {
                            j32 = Long.MIN_VALUE;
                        } else {
                            j32 = 4611686018427387904L;
                        }
                        j18 |= j32;
                    }
                    if ((j18 & 45114336485378L) != j4) {
                        if (zE22) {
                            j31 = 512;
                        } else {
                            j31 = 256;
                        }
                        j6 |= j31;
                    }
                    if ((j18 & 43980466167808L) != j4) {
                        if (zE22) {
                            j30 = 2147483648L;
                        } else {
                            j30 = FileUtils.ONE_GB;
                        }
                        j6 |= j30;
                    }
                } else {
                    dimension = dimension;
                    zE3 = z44;
                    observableBooleanI5 = null;
                    zE22 = false;
                }
                j24 = j18 & 43980465176576L;
                observableBoolean12 = observableBooleanI5;
                if (j24 != j4) {
                    if (o0VarT5 != null) {
                        observableField2 = o0VarT5.s4;
                    } else {
                        observableField2 = null;
                    }
                    zE4 = zE22;
                    R(16, observableField2);
                    if (observableField2 != null) {
                        num = (Integer) observableField2.e();
                    } else {
                        num = null;
                    }
                    if (androidx.databinding.z.F(num) == 0) {
                        z46 = true;
                    } else {
                        z46 = false;
                    }
                    if (j24 != j4) {
                        if (z46) {
                            j29 = 536870914;
                        } else {
                            j29 = 268435457;
                        }
                        j6 |= j29;
                    }
                    frameLayout = this.E;
                    if (z46) {
                        dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                    } else {
                        dimension3 = frameLayout.getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                    }
                    if (z46) {
                        f6 = dimension3;
                        dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_56dp);
                    } else {
                        f6 = dimension3;
                        dimension2 = getRoot().getResources().getDimension(in.swiggy.android.commonapp.f.dimen_0dp);
                    }
                } else {
                    zE4 = zE22;
                    dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
                if ((j18 & 43980532219904L) != j4) {
                    if (o0VarT5 != null) {
                        observableBooleanD4 = o0VarT5.D4();
                    } else {
                        observableBooleanD4 = null;
                    }
                    f7 = dimension2;
                    R(26, observableBooleanD4);
                    if (observableBooleanD4 != null) {
                    }
                    j25 = j18 & 48379048493056L;
                    if (j25 != j4) {
                        if (o0VarT5 != null) {
                            observableBoolean16 = o0VarT5.O3;
                        } else {
                            observableBoolean16 = null;
                        }
                        o0Var2 = o0VarT5;
                        R(29, observableBoolean16);
                        if (observableBoolean16 != null) {
                            zE5 = observableBoolean16.e();
                        } else {
                            zE5 = false;
                        }
                        if (j25 != j4) {
                            if (zE5) {
                                j28 = 8192;
                            } else {
                                j28 = 4096;
                            }
                            j6 |= j28;
                        }
                    } else {
                        o0Var2 = o0VarT5;
                        zE5 = false;
                    }
                    if ((j18 & 43981538852864L) != j4) {
                        if (o0Var2 != null) {
                            nVarM4 = o0Var2.m4();
                        } else {
                            nVarM4 = null;
                        }
                        R(30, nVarM4);
                    } else {
                        nVarM4 = null;
                    }
                    if ((j18 & 43989055045632L) != j4) {
                        if (o0Var2 != null) {
                            observableBooleanQ4 = o0Var2.q4();
                        } else {
                            observableBooleanQ4 = null;
                        }
                        nVar3 = nVarM4;
                        R(33, observableBooleanQ4);
                        if (observableBooleanQ4 != null) {
                        }
                        if ((j18 & 43980481888256L) != j4) {
                            if (o0Var2 != null) {
                                aVarG4 = o0Var2.g4();
                            } else {
                                aVarG4 = null;
                            }
                            if (aVarG4 != null) {
                                observableIntA = aVarG4.a();
                            } else {
                                observableIntA = null;
                            }
                            z43 = zE24;
                            R(24, observableIntA);
                            if (observableIntA != null) {
                            }
                            j26 = j18 & 46179490465280L;
                            if (j26 != j4) {
                                if (o0Var2 != null) {
                                    observableBooleanP5 = o0Var2.p4();
                                } else {
                                    observableBooleanP5 = null;
                                }
                                R(41, observableBooleanP5);
                                if (observableBooleanP5 != null) {
                                    zE25 = observableBooleanP5.e();
                                } else {
                                    zE25 = false;
                                }
                                if (j26 != j4) {
                                    if (zE25) {
                                        j27 = 8388608;
                                    } else {
                                        j27 = 4194304;
                                    }
                                    j6 |= j27;
                                }
                                boolean z41115 = zE23;
                                observableBooleanP4 = observableBooleanP5;
                                int i1119 = iE6;
                                z39 = zE25;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = i1119;
                                z41 = z45;
                                z40 = z41115;
                            } else {
                                iE5 = iE5;
                                j19 = j18;
                                observableBoolean11 = observableBoolean15;
                                fVar3 = fVarB4;
                                i14 = iE6;
                                z41 = z45;
                                z39 = false;
                                z40 = zE23;
                                observableBooleanP4 = null;
                            }
                        } else {
                            z43 = zE24;
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z41116 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i11110 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i11110;
                            z41 = z45;
                            z40 = z41116;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        nVar3 = nVarM4;
                    }
                    if ((j18 & 43980481888256L) != j4) {
                        if (o0Var2 != null) {
                            aVarG4 = o0Var2.g4();
                        } else {
                            aVarG4 = null;
                        }
                        if (aVarG4 != null) {
                            observableIntA = aVarG4.a();
                        } else {
                            observableIntA = null;
                        }
                        z43 = zE24;
                        R(24, observableIntA);
                        if (observableIntA != null) {
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z41117 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i11111 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i11111;
                            z41 = z45;
                            z40 = z41117;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        z43 = zE24;
                    }
                    j26 = j18 & 46179490465280L;
                    if (j26 != j4) {
                        if (o0Var2 != null) {
                            observableBooleanP5 = o0Var2.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        R(41, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE25 = observableBooleanP5.e();
                        } else {
                            zE25 = false;
                        }
                        if (j26 != j4) {
                            if (zE25) {
                                j27 = 8388608;
                            } else {
                                j27 = 4194304;
                            }
                            j6 |= j27;
                        }
                        boolean z41118 = zE23;
                        observableBooleanP4 = observableBooleanP5;
                        int i11112 = iE6;
                        z39 = zE25;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = i11112;
                        z41 = z45;
                        z40 = z41118;
                    } else {
                        iE5 = iE5;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = iE6;
                        z41 = z45;
                        z39 = false;
                        z40 = zE23;
                        observableBooleanP4 = null;
                    }
                } else {
                    f7 = dimension2;
                }
                j25 = j18 & 48379048493056L;
                if (j25 != j4) {
                    if (o0VarT5 != null) {
                        observableBoolean16 = o0VarT5.O3;
                    } else {
                        observableBoolean16 = null;
                    }
                    o0Var2 = o0VarT5;
                    R(29, observableBoolean16);
                    if (observableBoolean16 != null) {
                        zE5 = observableBoolean16.e();
                    } else {
                        zE5 = false;
                    }
                    if (j25 != j4) {
                        if (zE5) {
                            j28 = 8192;
                        } else {
                            j28 = 4096;
                        }
                        j6 |= j28;
                    }
                } else {
                    o0Var2 = o0VarT5;
                    zE5 = false;
                }
                if ((j18 & 43981538852864L) != j4) {
                    if (o0Var2 != null) {
                        nVarM4 = o0Var2.m4();
                    } else {
                        nVarM4 = null;
                    }
                    R(30, nVarM4);
                } else {
                    nVarM4 = null;
                }
                if ((j18 & 43989055045632L) != j4) {
                    if (o0Var2 != null) {
                        observableBooleanQ4 = o0Var2.q4();
                    } else {
                        observableBooleanQ4 = null;
                    }
                    nVar3 = nVarM4;
                    R(33, observableBooleanQ4);
                    if (observableBooleanQ4 != null) {
                    }
                    if ((j18 & 43980481888256L) != j4) {
                        if (o0Var2 != null) {
                            aVarG4 = o0Var2.g4();
                        } else {
                            aVarG4 = null;
                        }
                        if (aVarG4 != null) {
                            observableIntA = aVarG4.a();
                        } else {
                            observableIntA = null;
                        }
                        z43 = zE24;
                        R(24, observableIntA);
                        if (observableIntA != null) {
                        }
                        j26 = j18 & 46179490465280L;
                        if (j26 != j4) {
                            if (o0Var2 != null) {
                                observableBooleanP5 = o0Var2.p4();
                            } else {
                                observableBooleanP5 = null;
                            }
                            R(41, observableBooleanP5);
                            if (observableBooleanP5 != null) {
                                zE25 = observableBooleanP5.e();
                            } else {
                                zE25 = false;
                            }
                            if (j26 != j4) {
                                if (zE25) {
                                    j27 = 8388608;
                                } else {
                                    j27 = 4194304;
                                }
                                j6 |= j27;
                            }
                            boolean z41119 = zE23;
                            observableBooleanP4 = observableBooleanP5;
                            int i11113 = iE6;
                            z39 = zE25;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = i11113;
                            z41 = z45;
                            z40 = z41119;
                        } else {
                            iE5 = iE5;
                            j19 = j18;
                            observableBoolean11 = observableBoolean15;
                            fVar3 = fVarB4;
                            i14 = iE6;
                            z41 = z45;
                            z39 = false;
                            z40 = zE23;
                            observableBooleanP4 = null;
                        }
                    } else {
                        z43 = zE24;
                    }
                    j26 = j18 & 46179490465280L;
                    if (j26 != j4) {
                        if (o0Var2 != null) {
                            observableBooleanP5 = o0Var2.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        R(41, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE25 = observableBooleanP5.e();
                        } else {
                            zE25 = false;
                        }
                        if (j26 != j4) {
                            if (zE25) {
                                j27 = 8388608;
                            } else {
                                j27 = 4194304;
                            }
                            j6 |= j27;
                        }
                        boolean z411110 = zE23;
                        observableBooleanP4 = observableBooleanP5;
                        int i11114 = iE6;
                        z39 = zE25;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = i11114;
                        z41 = z45;
                        z40 = z411110;
                    } else {
                        iE5 = iE5;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = iE6;
                        z41 = z45;
                        z39 = false;
                        z40 = zE23;
                        observableBooleanP4 = null;
                    }
                } else {
                    nVar3 = nVarM4;
                }
                if ((j18 & 43980481888256L) != j4) {
                    if (o0Var2 != null) {
                        aVarG4 = o0Var2.g4();
                    } else {
                        aVarG4 = null;
                    }
                    if (aVarG4 != null) {
                        observableIntA = aVarG4.a();
                    } else {
                        observableIntA = null;
                    }
                    z43 = zE24;
                    R(24, observableIntA);
                    if (observableIntA != null) {
                    }
                    j26 = j18 & 46179490465280L;
                    if (j26 != j4) {
                        if (o0Var2 != null) {
                            observableBooleanP5 = o0Var2.p4();
                        } else {
                            observableBooleanP5 = null;
                        }
                        R(41, observableBooleanP5);
                        if (observableBooleanP5 != null) {
                            zE25 = observableBooleanP5.e();
                        } else {
                            zE25 = false;
                        }
                        if (j26 != j4) {
                            if (zE25) {
                                j27 = 8388608;
                            } else {
                                j27 = 4194304;
                            }
                            j6 |= j27;
                        }
                        boolean z411111 = zE23;
                        observableBooleanP4 = observableBooleanP5;
                        int i11115 = iE6;
                        z39 = zE25;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = i11115;
                        z41 = z45;
                        z40 = z411111;
                    } else {
                        iE5 = iE5;
                        j19 = j18;
                        observableBoolean11 = observableBoolean15;
                        fVar3 = fVarB4;
                        i14 = iE6;
                        z41 = z45;
                        z39 = false;
                        z40 = zE23;
                        observableBooleanP4 = null;
                    }
                } else {
                    z43 = zE24;
                }
                j26 = j18 & 46179490465280L;
                if (j26 != j4) {
                    if (o0Var2 != null) {
                        observableBooleanP5 = o0Var2.p4();
                    } else {
                        observableBooleanP5 = null;
                    }
                    R(41, observableBooleanP5);
                    if (observableBooleanP5 != null) {
                        zE25 = observableBooleanP5.e();
                    } else {
                        zE25 = false;
                    }
                    if (j26 != j4) {
                        if (zE25) {
                            j27 = 8388608;
                        } else {
                            j27 = 4194304;
                        }
                        j6 |= j27;
                    }
                    boolean z411112 = zE23;
                    observableBooleanP4 = observableBooleanP5;
                    int i11116 = iE6;
                    z39 = zE25;
                    j19 = j18;
                    observableBoolean11 = observableBoolean15;
                    fVar3 = fVarB4;
                    i14 = i11116;
                    z41 = z45;
                    z40 = z411112;
                } else {
                    iE5 = iE5;
                    j19 = j18;
                    observableBoolean11 = observableBoolean15;
                    fVar3 = fVarB4;
                    i14 = iE6;
                    z41 = z45;
                    z39 = false;
                    z40 = zE23;
                    observableBooleanP4 = null;
                }
            } else {
                iE4 = iE4;
                observableBoolean = observableBoolean;
                zE2 = zE16;
                j6 = j3;
                j19 = j18;
                observableBooleanP4 = null;
                z39 = false;
                z40 = false;
                i14 = 0;
                z41 = false;
                observableBoolean11 = null;
                fVar3 = null;
                bVarE5 = null;
                p0Var2 = null;
                z7 = false;
                dVarC = null;
                z42 = false;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                zE3 = false;
                f6 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                observableBoolean12 = null;
                zE4 = false;
                f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                zE5 = false;
                o0Var2 = null;
                nVar3 = null;
                z43 = false;
                iE5 = 0;
            }
            j20 = j19 & 44392781971456L;
            if (j20 != j4) {
                if (kVar != null) {
                    cVarF5 = kVar.f4();
                } else {
                    cVarF5 = null;
                }
                if (cVarF5 != null) {
                    ObservableBoolean observableBoolean211 = cVarF5.n;
                    observableField = cVarF5.f41651i;
                    observableBoolean14 = observableBoolean211;
                } else {
                    observableField = null;
                    observableBoolean14 = null;
                }
                R(37, observableBoolean14);
                R(38, observableField);
                if (observableBoolean14 != null) {
                    zE19 = observableBoolean14.e();
                } else {
                    zE19 = false;
                }
                if (j20 != j4) {
                    if (zE19) {
                        j23 = 2048;
                    } else {
                        j23 = FileUtils.ONE_KB;
                    }
                    j6 |= j23;
                }
                if (observableField != null) {
                    f8 = (Float) observableField.e();
                } else {
                    f8 = null;
                }
                fD = androidx.databinding.z.D(f8);
                cVar2 = cVarF5;
            } else {
                j19 = j19;
                cVar2 = null;
                zE19 = false;
                fD = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            j21 = j19 & 44049184620672L;
            if (j21 != j4) {
                if (kVar != null) {
                    iVarL5 = kVar.L4();
                } else {
                    iVarL5 = null;
                }
                if (iVarL5 != null) {
                    observableBoolean13 = iVarL5.w;
                } else {
                    observableBoolean13 = null;
                }
                iVarL4 = iVarL5;
                R(36, observableBoolean13);
                if (observableBoolean13 != null) {
                    zE20 = observableBoolean13.e();
                } else {
                    zE20 = false;
                }
                if (j21 != j4) {
                    if (zE20) {
                        j22 = 576460752303423488L;
                    } else {
                        j22 = 288230376151711744L;
                    }
                    j19 |= j22;
                }
                boolean z52 = z43;
                observableBooleanI4 = observableBoolean12;
                z10 = z52;
                i7 = i13;
                fVar = fVar3;
                dVar = dVarC;
                nVar = nVar3;
                zE = z39;
                z8 = zE17;
                fVar2 = fVarY3;
                i3 = iE4;
                f5 = f7;
                f2 = fD;
                bVarE4 = bVarE5;
                j5 = j19;
                yVar = yVarS5;
                i1Var = i1VarB5;
                z2 = z42;
                i6 = i12;
                i5 = i14;
                b2Var = b2VarY4;
                z3 = z41;
                z = z40;
                p0Var = p0Var2;
                f3 = dimension;
                z9 = z38;
                z4 = zE20;
                i2 = iE3;
                i4 = iE5;
                o0VarT4 = o0Var2;
                f4 = f6;
                observableBoolean2 = observableBoolean11;
                z6 = zE19;
                cVar = cVar2;
            } else {
                in.swiggy.android.discovery.backToTop.c cVar4 = cVar2;
                boolean z53 = z43;
                observableBooleanI4 = observableBoolean12;
                z10 = z53;
                i2 = iE3;
                i7 = i13;
                fVar = fVar3;
                dVar = dVarC;
                nVar = nVar3;
                i4 = iE5;
                iVarL4 = null;
                zE = z39;
                z8 = zE17;
                fVar2 = fVarY3;
                i3 = iE4;
                f5 = f7;
                o0VarT4 = o0Var2;
                f2 = fD;
                bVarE4 = bVarE5;
                f4 = f6;
                j5 = j19;
                yVar = yVarS5;
                i1Var = i1VarB5;
                observableBoolean2 = observableBoolean11;
                z2 = z42;
                z6 = zE19;
                i6 = i12;
                cVar = cVar4;
                i5 = i14;
                b2Var = b2VarY4;
                z3 = z41;
                z = z40;
                p0Var = p0Var2;
                f3 = dimension;
                z9 = z38;
                z4 = false;
            }
        } else {
            j4 = 0;
            j5 = j2;
            j6 = j3;
            i2 = 0;
            dVar = null;
            cVar = null;
            i3 = 0;
            p0Var = null;
            b2Var = null;
            i1Var = null;
            i4 = 0;
            z = false;
            i5 = 0;
            z2 = false;
            z3 = false;
            fVar = null;
            fVar2 = null;
            z4 = false;
            z5 = false;
            z6 = false;
            zE = false;
            yVar = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            observableBoolean = null;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            z7 = false;
            z8 = false;
            zE2 = false;
            i6 = 0;
            z9 = false;
            zE3 = false;
            observableBoolean2 = null;
            z10 = false;
            zE4 = false;
            bVarE4 = null;
            zE5 = false;
            f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f5 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            observableBooleanI4 = null;
            o0VarT4 = null;
            observableBooleanP4 = null;
            iVarL4 = null;
            i7 = 0;
            nVar = null;
        }
        if ((j5 & 873698327709876224L) == j4 && (j6 & 38912) == j4) {
            i8 = i5;
            z11 = z2;
            z14 = z3;
            yVar3 = yVar;
            iE2 = 0;
            zE7 = false;
            z13 = false;
            z15 = false;
            i9 = 0;
        } else {
            if ((j6 & 2048) == j4 || kVar == null) {
                i8 = i5;
                z11 = z2;
            } else {
                i8 = i5;
                z11 = z2;
                z12 = kVar.f42242d.c() == BusinessLine.Instamart;
                if ((j5 & 297237575406452736L) == j4 || (j6 & 32768) != j4) {
                    if (kVar != null) {
                        yVarS4 = kVar.s4();
                    } else {
                        yVarS4 = yVar;
                    }
                    if ((j5 & 9007199254740992L) != j4) {
                        z13 = z12;
                        if (yVarS4 != null) {
                            observableBoolean4 = yVarS4.W1;
                        } else {
                            observableBoolean4 = observableBoolean;
                        }
                        z14 = z3;
                        R(6, observableBoolean4);
                        if (observableBoolean4 != null) {
                            zE2 = observableBoolean4.e();
                        }
                        if ((j5 & 43980465111104L) != j4) {
                            if (zE2) {
                                j7 = 524288;
                            } else {
                                j7 = 262144;
                            }
                            j6 |= j7;
                        }
                    } else {
                        z13 = z12;
                        z14 = z3;
                    }
                    if ((j6 & 32768) == j4) {
                        zE6 = false;
                    } else {
                        if (yVarS4 != null) {
                            observableBoolean3 = yVarS4.y1;
                        } else {
                            observableBoolean3 = null;
                        }
                        R(12, observableBoolean3);
                        if (observableBoolean3 != null) {
                            zE6 = observableBoolean3.e();
                        } else {
                            zE6 = false;
                        }
                    }
                    if ((j5 & 288230376151711744L) != j4) {
                        if (yVarS4 != null) {
                            cVarF4 = yVarS4.f4();
                        } else {
                            cVarF4 = null;
                        }
                        if (cVarF4 != null) {
                            observableInt = cVarF4.s;
                        } else {
                            observableInt = null;
                        }
                        z15 = zE6;
                        R(7, observableInt);
                        iE = observableInt != null ? observableInt.e() : 0;
                        j8 = j5 & 576460752303423488L;
                        if (j8 == j4 || (j6 & 4096) != j4) {
                            if (kVar != null) {
                                iVarL4 = kVar.L4();
                            }
                            i9 = iE;
                            iVar = iVarL4;
                            if (j8 != j4) {
                                if (iVar != null) {
                                    observableIntE = iVar.e();
                                } else {
                                    observableIntE = null;
                                }
                                yVar2 = yVarS4;
                                R(15, observableIntE);
                                iE2 = observableIntE != null ? observableIntE.e() : 0;
                                if ((j6 & 4096) != j4) {
                                    if (iVar != null) {
                                        observableBoolean5 = iVar.x;
                                    } else {
                                        observableBoolean5 = null;
                                    }
                                    R(42, observableBoolean5);
                                    if (observableBoolean5 != null) {
                                        zE7 = observableBoolean5.e();
                                        yVar3 = yVar2;
                                    }
                                }
                                yVar3 = yVar2;
                            } else {
                                yVar2 = yVarS4;
                            }
                            if ((j6 & 4096) != j4) {
                                if (iVar != null) {
                                    observableBoolean5 = iVar.x;
                                } else {
                                    observableBoolean5 = null;
                                }
                                R(42, observableBoolean5);
                                if (observableBoolean5 != null) {
                                    zE7 = observableBoolean5.e();
                                    yVar3 = yVar2;
                                }
                            }
                            yVar3 = yVar2;
                        } else {
                            i9 = iE;
                            yVar3 = yVarS4;
                            iE2 = 0;
                        }
                        zE7 = false;
                    } else {
                        z15 = zE6;
                    }
                } else {
                    z14 = z3;
                    yVarS4 = yVar;
                    z15 = false;
                    z13 = z12;
                }
                j8 = j5 & 576460752303423488L;
                if (j8 == j4) {
                    if (kVar != null) {
                        iVarL4 = kVar.L4();
                    }
                    i9 = iE;
                    iVar = iVarL4;
                    if (j8 != j4) {
                        if (iVar != null) {
                            observableIntE = iVar.e();
                        } else {
                            observableIntE = null;
                        }
                        yVar2 = yVarS4;
                        R(15, observableIntE);
                        if (observableIntE != null) {
                        }
                        if ((j6 & 4096) != j4) {
                            if (iVar != null) {
                                observableBoolean5 = iVar.x;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(42, observableBoolean5);
                            if (observableBoolean5 != null) {
                                zE7 = observableBoolean5.e();
                                yVar3 = yVar2;
                            }
                        }
                        yVar3 = yVar2;
                        zE7 = false;
                    } else {
                        yVar2 = yVarS4;
                    }
                    if ((j6 & 4096) != j4) {
                        if (iVar != null) {
                            observableBoolean5 = iVar.x;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(42, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE7 = observableBoolean5.e();
                            yVar3 = yVar2;
                        }
                    }
                    yVar3 = yVar2;
                    zE7 = false;
                } else {
                    if (kVar != null) {
                        iVarL4 = kVar.L4();
                    }
                    i9 = iE;
                    iVar = iVarL4;
                    if (j8 != j4) {
                        if (iVar != null) {
                            observableIntE = iVar.e();
                        } else {
                            observableIntE = null;
                        }
                        yVar2 = yVarS4;
                        R(15, observableIntE);
                        if (observableIntE != null) {
                        }
                        if ((j6 & 4096) != j4) {
                            if (iVar != null) {
                                observableBoolean5 = iVar.x;
                            } else {
                                observableBoolean5 = null;
                            }
                            R(42, observableBoolean5);
                            if (observableBoolean5 != null) {
                                zE7 = observableBoolean5.e();
                                yVar3 = yVar2;
                            }
                        }
                        yVar3 = yVar2;
                        zE7 = false;
                    } else {
                        yVar2 = yVarS4;
                    }
                    if ((j6 & 4096) != j4) {
                        if (iVar != null) {
                            observableBoolean5 = iVar.x;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(42, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE7 = observableBoolean5.e();
                            yVar3 = yVar2;
                        }
                    }
                    yVar3 = yVar2;
                    zE7 = false;
                }
            }
            if ((j5 & 297237575406452736L) == j4) {
                if (kVar != null) {
                    yVarS4 = kVar.s4();
                } else {
                    yVarS4 = yVar;
                }
                if ((j5 & 9007199254740992L) != j4) {
                    z13 = z12;
                    if (yVarS4 != null) {
                        observableBoolean4 = yVarS4.W1;
                    } else {
                        observableBoolean4 = observableBoolean;
                    }
                    z14 = z3;
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        zE2 = observableBoolean4.e();
                    }
                    if ((j5 & 43980465111104L) != j4) {
                        if (zE2) {
                            j7 = 524288;
                        } else {
                            j7 = 262144;
                        }
                        j6 |= j7;
                    }
                } else {
                    z13 = z12;
                    z14 = z3;
                }
                if ((j6 & 32768) == j4) {
                    zE6 = false;
                } else {
                    if (yVarS4 != null) {
                        observableBoolean3 = yVarS4.y1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        zE6 = observableBoolean3.e();
                    } else {
                        zE6 = false;
                    }
                }
                if ((j5 & 288230376151711744L) != j4) {
                    if (yVarS4 != null) {
                        cVarF4 = yVarS4.f4();
                    } else {
                        cVarF4 = null;
                    }
                    if (cVarF4 != null) {
                        observableInt = cVarF4.s;
                    } else {
                        observableInt = null;
                    }
                    z15 = zE6;
                    R(7, observableInt);
                    if (observableInt != null) {
                    }
                } else {
                    z15 = zE6;
                }
            } else {
                if (kVar != null) {
                    yVarS4 = kVar.s4();
                } else {
                    yVarS4 = yVar;
                }
                if ((j5 & 9007199254740992L) != j4) {
                    z13 = z12;
                    if (yVarS4 != null) {
                        observableBoolean4 = yVarS4.W1;
                    } else {
                        observableBoolean4 = observableBoolean;
                    }
                    z14 = z3;
                    R(6, observableBoolean4);
                    if (observableBoolean4 != null) {
                        zE2 = observableBoolean4.e();
                    }
                    if ((j5 & 43980465111104L) != j4) {
                        if (zE2) {
                            j7 = 524288;
                        } else {
                            j7 = 262144;
                        }
                        j6 |= j7;
                    }
                } else {
                    z13 = z12;
                    z14 = z3;
                }
                if ((j6 & 32768) == j4) {
                    zE6 = false;
                } else {
                    if (yVarS4 != null) {
                        observableBoolean3 = yVarS4.y1;
                    } else {
                        observableBoolean3 = null;
                    }
                    R(12, observableBoolean3);
                    if (observableBoolean3 != null) {
                        zE6 = observableBoolean3.e();
                    } else {
                        zE6 = false;
                    }
                }
                if ((j5 & 288230376151711744L) != j4) {
                    if (yVarS4 != null) {
                        cVarF4 = yVarS4.f4();
                    } else {
                        cVarF4 = null;
                    }
                    if (cVarF4 != null) {
                        observableInt = cVarF4.s;
                    } else {
                        observableInt = null;
                    }
                    z15 = zE6;
                    R(7, observableInt);
                    if (observableInt != null) {
                    }
                } else {
                    z15 = zE6;
                }
            }
            j8 = j5 & 576460752303423488L;
            if (j8 == j4) {
                if (kVar != null) {
                    iVarL4 = kVar.L4();
                }
                i9 = iE;
                iVar = iVarL4;
                if (j8 != j4) {
                    if (iVar != null) {
                        observableIntE = iVar.e();
                    } else {
                        observableIntE = null;
                    }
                    yVar2 = yVarS4;
                    R(15, observableIntE);
                    if (observableIntE != null) {
                    }
                    if ((j6 & 4096) != j4) {
                        if (iVar != null) {
                            observableBoolean5 = iVar.x;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(42, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE7 = observableBoolean5.e();
                            yVar3 = yVar2;
                        }
                    }
                    yVar3 = yVar2;
                    zE7 = false;
                } else {
                    yVar2 = yVarS4;
                }
                if ((j6 & 4096) != j4) {
                    if (iVar != null) {
                        observableBoolean5 = iVar.x;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(42, observableBoolean5);
                    if (observableBoolean5 != null) {
                        zE7 = observableBoolean5.e();
                        yVar3 = yVar2;
                    }
                }
                yVar3 = yVar2;
                zE7 = false;
            } else {
                if (kVar != null) {
                    iVarL4 = kVar.L4();
                }
                i9 = iE;
                iVar = iVarL4;
                if (j8 != j4) {
                    if (iVar != null) {
                        observableIntE = iVar.e();
                    } else {
                        observableIntE = null;
                    }
                    yVar2 = yVarS4;
                    R(15, observableIntE);
                    if (observableIntE != null) {
                    }
                    if ((j6 & 4096) != j4) {
                        if (iVar != null) {
                            observableBoolean5 = iVar.x;
                        } else {
                            observableBoolean5 = null;
                        }
                        R(42, observableBoolean5);
                        if (observableBoolean5 != null) {
                            zE7 = observableBoolean5.e();
                            yVar3 = yVar2;
                        }
                    }
                    yVar3 = yVar2;
                    zE7 = false;
                } else {
                    yVar2 = yVarS4;
                }
                if ((j6 & 4096) != j4) {
                    if (iVar != null) {
                        observableBoolean5 = iVar.x;
                    } else {
                        observableBoolean5 = null;
                    }
                    R(42, observableBoolean5);
                    if (observableBoolean5 != null) {
                        zE7 = observableBoolean5.e();
                        yVar3 = yVar2;
                    }
                }
                yVar3 = yVar2;
                zE7 = false;
            }
        }
        if ((j6 & 131072) != j4) {
            ObservableBoolean observableBoolean30 = fVar != null ? fVar.f42822h : observableBoolean2;
            i10 = iE2;
            R(34, observableBoolean30);
            if (observableBoolean30 != null) {
                zE3 = observableBoolean30.e();
            }
            if ((j5 & 43997644980224L) != j4) {
                j6 |= zE3 ? 2097152L : FileUtils.ONE_MB;
            }
        } else {
            i10 = iE2;
        }
        long j42 = j5 & 43980473499712L;
        if (j42 == j4) {
            i11 = 0;
        } else {
            if (!z9) {
                zE2 = false;
            }
            if (j42 != j4) {
                j5 |= zE2 ? 2305843009213693952L : FileUtils.ONE_EB;
            }
            if (zE2) {
                i11 = 0;
            } else {
                i11 = 8;
            }
        }
        if ((j5 & 44049184620672L) == j4) {
            i9 = 0;
        } else if (z4) {
            i9 = i10;
        }
        if ((j5 & 44392781971456L) != j4) {
            if (!z6) {
                z13 = false;
            }
            z16 = z13;
        } else {
            z16 = false;
        }
        if ((j5 & 48379048493056L) == j4) {
            zE7 = false;
        } else if (zE5) {
            zE7 = true;
        }
        long j43 = j5 & 46179488380928L;
        if (j43 != j4) {
            if (!z5) {
                z15 = false;
            }
            if (j43 != j4) {
                j5 = z15 ? j5 | 2251799813685248L : j5 | FileUtils.ONE_PB;
            }
        } else {
            z15 = false;
        }
        if ((j5 & 43997682729217L) != j4) {
            if (!z8) {
                zE3 = false;
            }
            z17 = zE3;
        } else {
            z17 = false;
        }
        if ((j5 & 2251799813685248L) != j4) {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            }
            if (o0VarT4 != null) {
                observableBooleanI4 = o0VarT4.i4();
            }
            ObservableBoolean observableBoolean31 = observableBooleanI4;
            R(13, observableBoolean31);
            if (observableBoolean31 != null) {
                zE4 = observableBoolean31.e();
            }
            if ((j5 & 45079976747008L) != j4) {
                j5 |= zE4 ? 140737488355328L : 70368744177664L;
            }
            if ((j5 & 44014825906178L) != j4) {
                j5 |= zE4 ? Long.MIN_VALUE : 4611686018427387904L;
            }
            if ((j5 & 45114336485378L) != j4) {
                j6 |= zE4 ? 512L : 256L;
            }
            if ((j5 & 43980466167808L) != j4) {
                j6 |= zE4 ? 2147483648L : FileUtils.ONE_GB;
            }
            z18 = !zE4;
        } else {
            z18 = false;
        }
        long j44 = j5 & 46179488380928L;
        if (j44 != j4) {
            if (!z15) {
                z18 = false;
            }
            if (j44 != j4) {
                j5 = z18 ? j5 | 562949953421312L : j5 | 281474976710656L;
            }
        } else {
            z18 = false;
        }
        boolean z54 = z18;
        if ((j5 & (-9222668349412999168L)) == j4 && (j6 & 2147484160L) == j4) {
            z21 = zE;
            o0Var = o0VarT4;
            observableBoolean7 = null;
            observableBooleanD6 = null;
            zE11 = false;
            zE8 = false;
            zE9 = false;
            z20 = false;
        } else {
            if (kVar != null) {
                o0VarT4 = kVar.t4();
            }
            if ((j6 & 2147483648L) != j4) {
                if (o0VarT4 != null) {
                    bVarE4 = o0VarT4.e4();
                }
                observableBooleanS3 = bVarE4 != null ? bVarE4.S3() : null;
                R(20, observableBooleanS3);
                zE8 = observableBooleanS3 != null ? observableBooleanS3.e() : false;
                j9 = j5 & Long.MIN_VALUE;
                if (j9 == j4 || (j6 & 512) != j4) {
                    if (o0VarT4 != null) {
                        observableBooleanZ4 = o0VarT4.Z4();
                    } else {
                        observableBooleanZ4 = null;
                    }
                    observableBoolean6 = observableBooleanS3;
                    R(35, observableBooleanZ4);
                    if (observableBooleanZ4 != null) {
                        zE9 = observableBooleanZ4.e();
                    } else {
                        zE9 = false;
                    }
                    if (j9 != j4) {
                        if (zE9) {
                            j5 |= 144115188075855872L;
                        } else {
                            j5 |= 72057594037927936L;
                        }
                    }
                    z19 = (j6 & 512) != j4 ? !zE9 : false;
                    if ((j5 & 140737488355328L) != j4) {
                        if (o0VarT4 != null) {
                            observableBooleanD5 = o0VarT4.d5();
                        } else {
                            observableBooleanD5 = null;
                        }
                        z20 = z19;
                        R(40, observableBooleanD5);
                        zE10 = observableBooleanD5 != null ? observableBooleanD5.e() : false;
                        if ((j5 & 562949953421312L) != j4) {
                            if (o0VarT4 != null) {
                                observableBooleanP4 = o0VarT4.p4();
                            }
                            observableBooleanD6 = observableBooleanD5;
                            zE11 = zE10;
                            observableBoolean8 = observableBooleanP4;
                            R(41, observableBoolean8);
                            if (observableBoolean8 != null) {
                                zE = observableBoolean8.e();
                            }
                            if ((j5 & 46179490465280L) != j4) {
                                if (zE) {
                                    j10 = 8388608;
                                } else {
                                    j10 = 4194304;
                                }
                                j6 |= j10;
                            }
                        } else {
                            observableBooleanD6 = observableBooleanD5;
                            zE11 = zE10;
                        }
                        z21 = zE;
                        o0Var = o0VarT4;
                        observableBoolean7 = observableBoolean6;
                    } else {
                        zE9 = zE9;
                        z20 = z19;
                        observableBooleanD5 = null;
                    }
                    if ((j5 & 562949953421312L) != j4) {
                        if (o0VarT4 != null) {
                            observableBooleanP4 = o0VarT4.p4();
                        }
                        observableBooleanD6 = observableBooleanD5;
                        zE11 = zE10;
                        observableBoolean8 = observableBooleanP4;
                        R(41, observableBoolean8);
                        if (observableBoolean8 != null) {
                            zE = observableBoolean8.e();
                        }
                        if ((j5 & 46179490465280L) != j4) {
                            if (zE) {
                                j10 = 8388608;
                            } else {
                                j10 = 4194304;
                            }
                            j6 |= j10;
                        }
                    } else {
                        observableBooleanD6 = observableBooleanD5;
                        zE11 = zE10;
                    }
                    z21 = zE;
                    o0Var = o0VarT4;
                    observableBoolean7 = observableBoolean6;
                } else {
                    observableBoolean6 = observableBooleanS3;
                    zE9 = false;
                }
                if ((j5 & 140737488355328L) != j4) {
                    if (o0VarT4 != null) {
                        observableBooleanD5 = o0VarT4.d5();
                    } else {
                        observableBooleanD5 = null;
                    }
                    z20 = z19;
                    R(40, observableBooleanD5);
                    if (observableBooleanD5 != null) {
                    }
                    if ((j5 & 562949953421312L) != j4) {
                        if (o0VarT4 != null) {
                            observableBooleanP4 = o0VarT4.p4();
                        }
                        observableBooleanD6 = observableBooleanD5;
                        zE11 = zE10;
                        observableBoolean8 = observableBooleanP4;
                        R(41, observableBoolean8);
                        if (observableBoolean8 != null) {
                            zE = observableBoolean8.e();
                        }
                        if ((j5 & 46179490465280L) != j4) {
                            if (zE) {
                                j10 = 8388608;
                            } else {
                                j10 = 4194304;
                            }
                            j6 |= j10;
                        }
                    } else {
                        observableBooleanD6 = observableBooleanD5;
                        zE11 = zE10;
                    }
                    z21 = zE;
                    o0Var = o0VarT4;
                    observableBoolean7 = observableBoolean6;
                } else {
                    zE9 = zE9;
                    z20 = z19;
                    observableBooleanD5 = null;
                }
                if ((j5 & 562949953421312L) != j4) {
                    if (o0VarT4 != null) {
                        observableBooleanP4 = o0VarT4.p4();
                    }
                    observableBooleanD6 = observableBooleanD5;
                    zE11 = zE10;
                    observableBoolean8 = observableBooleanP4;
                    R(41, observableBoolean8);
                    if (observableBoolean8 != null) {
                        zE = observableBoolean8.e();
                    }
                    if ((j5 & 46179490465280L) != j4) {
                        if (zE) {
                            j10 = 8388608;
                        } else {
                            j10 = 4194304;
                        }
                        j6 |= j10;
                    }
                } else {
                    observableBooleanD6 = observableBooleanD5;
                    zE11 = zE10;
                }
                z21 = zE;
                o0Var = o0VarT4;
                observableBoolean7 = observableBoolean6;
            } else {
                observableBooleanS3 = null;
            }
            j9 = j5 & Long.MIN_VALUE;
            if (j9 == j4) {
                if (o0VarT4 != null) {
                    observableBooleanZ4 = o0VarT4.Z4();
                } else {
                    observableBooleanZ4 = null;
                }
                observableBoolean6 = observableBooleanS3;
                R(35, observableBooleanZ4);
                if (observableBooleanZ4 != null) {
                    zE9 = observableBooleanZ4.e();
                } else {
                    zE9 = false;
                }
                if (j9 != j4) {
                    if (zE9) {
                        j5 |= 144115188075855872L;
                    } else {
                        j5 |= 72057594037927936L;
                    }
                }
                if ((j6 & 512) != j4) {
                }
            } else {
                if (o0VarT4 != null) {
                    observableBooleanZ4 = o0VarT4.Z4();
                } else {
                    observableBooleanZ4 = null;
                }
                observableBoolean6 = observableBooleanS3;
                R(35, observableBooleanZ4);
                if (observableBooleanZ4 != null) {
                    zE9 = observableBooleanZ4.e();
                } else {
                    zE9 = false;
                }
                if (j9 != j4) {
                    if (zE9) {
                        j5 |= 144115188075855872L;
                    } else {
                        j5 |= 72057594037927936L;
                    }
                }
                if ((j6 & 512) != j4) {
                }
            }
            if ((j5 & 140737488355328L) != j4) {
                if (o0VarT4 != null) {
                    observableBooleanD5 = o0VarT4.d5();
                } else {
                    observableBooleanD5 = null;
                }
                z20 = z19;
                R(40, observableBooleanD5);
                if (observableBooleanD5 != null) {
                }
                if ((j5 & 562949953421312L) != j4) {
                    if (o0VarT4 != null) {
                        observableBooleanP4 = o0VarT4.p4();
                    }
                    observableBooleanD6 = observableBooleanD5;
                    zE11 = zE10;
                    observableBoolean8 = observableBooleanP4;
                    R(41, observableBoolean8);
                    if (observableBoolean8 != null) {
                        zE = observableBoolean8.e();
                    }
                    if ((j5 & 46179490465280L) != j4) {
                        if (zE) {
                            j10 = 8388608;
                        } else {
                            j10 = 4194304;
                        }
                        j6 |= j10;
                    }
                } else {
                    observableBooleanD6 = observableBooleanD5;
                    zE11 = zE10;
                }
                z21 = zE;
                o0Var = o0VarT4;
                observableBoolean7 = observableBoolean6;
            } else {
                zE9 = zE9;
                z20 = z19;
                observableBooleanD5 = null;
            }
            if ((j5 & 562949953421312L) != j4) {
                if (o0VarT4 != null) {
                    observableBooleanP4 = o0VarT4.p4();
                }
                observableBooleanD6 = observableBooleanD5;
                zE11 = zE10;
                observableBoolean8 = observableBooleanP4;
                R(41, observableBoolean8);
                if (observableBoolean8 != null) {
                    zE = observableBoolean8.e();
                }
                if ((j5 & 46179490465280L) != j4) {
                    if (zE) {
                        j10 = 8388608;
                    } else {
                        j10 = 4194304;
                    }
                    j6 |= j10;
                }
            } else {
                observableBooleanD6 = observableBooleanD5;
                zE11 = zE10;
            }
            z21 = zE;
            o0Var = o0VarT4;
            observableBoolean7 = observableBoolean6;
        }
        if ((j5 & 45079976747008L) != j4) {
            z22 = zE4 ? zE11 : false;
        } else {
            z22 = false;
        }
        if ((j5 & 46179488380928L) != j4) {
            z23 = z54 ? z21 : false;
        } else {
            z23 = false;
        }
        long j45 = j5 & 45114336485378L;
        if (j45 != j4) {
            if (!zE4) {
                z20 = false;
            }
            if (j45 != j4) {
                j6 = z20 ? j6 | 32 : j6 | 16;
            }
        } else {
            z20 = false;
        }
        if ((j5 & 43980466167808L) != j4) {
            z24 = zE4 ? zE8 : false;
        } else {
            z24 = false;
        }
        if ((j5 & 72057594037927936L) != j4 || (j6 & 32) != j4) {
            z25 = z17;
            ObservableBoolean observableBoolean32 = o0Var != null ? o0Var.r4 : null;
            z26 = z;
            R(1, observableBoolean32);
            zE12 = observableBoolean32 != null ? observableBoolean32.e() : false;
            z27 = (j6 & 32) != j4 ? !zE12 : false;
            if ((j6 & 4194304) != j4) {
                z28 = zE12;
                if (kVar != null) {
                    observableBoolean10 = kVar.n2;
                } else {
                    observableBoolean10 = null;
                }
                z29 = z27;
                R(10, observableBoolean10);
                zE13 = observableBoolean10 != null ? observableBoolean10.e() : false;
                if ((j5 & Long.MIN_VALUE) != j4) {
                    z28 = false;
                } else if (zE9) {
                    z28 = true;
                }
                if (j45 != j4) {
                    if (!z20) {
                        z29 = false;
                    }
                    if (j45 != j4) {
                        if (z29) {
                            j17 = 33554432;
                        } else {
                            j17 = 16777216;
                        }
                        j6 |= j17;
                    }
                } else {
                    z29 = false;
                }
                j11 = j5 & 46179490465280L;
                if (j11 != j4) {
                    if (z21) {
                        zE13 = true;
                    }
                    if (j11 != j4) {
                        if (zE13) {
                            j16 = 134217728;
                        } else {
                            j16 = 67108864;
                        }
                        j6 |= j16;
                    }
                } else {
                    zE13 = false;
                }
                j12 = j5 & 44014825906178L;
                if (j12 != j4) {
                    if (!zE4) {
                        z28 = false;
                    }
                    if (j12 != j4) {
                        if (z28) {
                            j15 = 128;
                        } else {
                            j15 = 64;
                        }
                        j6 |= j15;
                    }
                } else {
                    z28 = false;
                }
                if ((j6 & 134217728) != j4) {
                    if (o0Var != null) {
                        t1VarW4 = o0Var.w4();
                    } else {
                        t1VarW4 = null;
                    }
                    if (t1VarW4 != null) {
                        observableBooleanY3 = t1VarW4.Y3();
                    } else {
                        observableBooleanY3 = null;
                    }
                    R(9, observableBooleanY3);
                    if (observableBooleanY3 != null) {
                        zE15 = observableBooleanY3.e();
                    } else {
                        zE15 = false;
                    }
                    z30 = !zE15;
                } else {
                    zE13 = zE13;
                    z30 = false;
                }
                if ((j6 & 128) != j4) {
                    if (o0Var != null) {
                        bVarE4 = o0Var.e4();
                    }
                    if (bVarE4 != null) {
                        observableBooleanS4 = bVarE4.S3();
                    } else {
                        observableBooleanS4 = observableBoolean7;
                    }
                    R(20, observableBooleanS4);
                    if (observableBooleanS4 != null) {
                        zE8 = observableBooleanS4.e();
                    }
                    z31 = !zE8;
                } else {
                    z31 = false;
                }
                bVar = bVarE4;
                if ((j6 & 33554432) != j4) {
                    if (o0Var != null) {
                        observableBooleanD6 = o0Var.d5();
                    }
                    observableBoolean9 = observableBooleanD6;
                    R(40, observableBoolean9);
                    if (observableBoolean9 != null) {
                        zE11 = observableBoolean9.e();
                    }
                    z32 = !zE11;
                } else {
                    z32 = false;
                }
                if (j12 != j4) {
                    if (!z28) {
                        z31 = false;
                    }
                    z33 = z31;
                } else {
                    z33 = false;
                }
                if (j45 != j4 || !z29) {
                    z32 = false;
                }
                if (r14 != 0) {
                    if (!zE13) {
                        z30 = false;
                    }
                    if (j11 != j4) {
                        if (z30) {
                            j14 = 36028797018963968L;
                        } else {
                            j14 = 18014398509481984L;
                        }
                        j5 |= j14;
                    }
                } else {
                    z30 = false;
                }
                if ((j5 & 36028797018963968L) != j4) {
                    if (o0Var != null) {
                        observableBooleanH4 = o0Var.h4();
                    } else {
                        observableBooleanH4 = null;
                    }
                    R(21, observableBooleanH4);
                    if (observableBooleanH4 != null) {
                        zE14 = observableBooleanH4.e();
                    } else {
                        zE14 = false;
                    }
                    z34 = !zE14;
                } else {
                    z33 = z33;
                    z34 = false;
                }
                j13 = j5 & 46179490465280L;
                if (j13 != j4 || !z30) {
                    z34 = false;
                }
                if ((j5 & 43980465635328L) != j4) {
                    in.swiggy.android.network.interceptors.v.A(this.w, i2);
                }
                if ((j5 & 35184372088832L) != j4) {
                    this.y.Z(8);
                    this.P.Z(0);
                }
                if ((j5 & 43980465111040L) != j4) {
                    this.y.a0(o0Var);
                    AppBarLayout appBarLayout2 = this.A;
                    appBarLayout2.getClass();
                    appBarLayout2.a(fVar2);
                    this.D.a0(o0Var);
                    this.D.Z(i1Var);
                    this.H.Z(bVar);
                    if (this.J.m()) {
                        this.J.g().N(225, dVar);
                    }
                    this.L.Z(kVar);
                    com.facebook.appevents.c.o0(this.N.getRoot(), p0Var);
                    this.N.Z(cVar);
                    this.O.a0(yVar3);
                    this.P.a0(o0Var);
                    this.Q.a0(yVar3);
                    this.R.Z(b2Var);
                    this.S.Z(b2Var);
                }
                if ((j5 & 46179488366592L) != j4) {
                    com.facebook.appevents.c.z0(this.z, z21);
                    com.facebook.appevents.c.z0(this.U, z21);
                }
                if ((j5 & 43980481888256L) != j4) {
                    float f9 = i4;
                    kotlin.jvm.internal.m.j0(this.z, f9);
                    kotlin.jvm.internal.m.j0(this.K, f9);
                }
                if ((j5 & 44049184620672L) != j4 && androidx.databinding.z.m() >= 16) {
                    this.A.setBackground(com.google.android.gms.dynamite.f.U(i9));
                }
                if ((j5 & 43980465111056L) != j4) {
                    in.swiggy.android.network.interceptors.v.F(this.A, i3);
                }
                if ((j5 & 43980532219904L) != j4) {
                    in.swiggy.android.n.a(this.A, z26);
                }
                if ((j5 & 43980465111044L) != j4) {
                    appBarLayout = this.A;
                    appBarLayout.getClass();
                    if (z7) {
                        appBarLayout.setExpanded(true);
                    }
                }
                if ((j5 & 43997682729217L) != j4) {
                    in.swiggy.android.mvvm.bindingadapters.d.c(this.A, i8, z11, z25, z14);
                }
                if (j13 != j4) {
                    com.facebook.appevents.c.z0(this.C, z34);
                }
                if ((j5 & 43980465176576L) != j4) {
                    kotlin.jvm.internal.m.e0(this.D.getRoot(), f5);
                    kotlin.jvm.internal.m.e0(this.E, f4);
                }
                if ((j5 & 45114336485378L) != j4) {
                    z37 = z32;
                    com.facebook.appevents.c.z0(this.E, z37);
                    if (!this.I.m()) {
                        com.facebook.appevents.c.z0(this.I.l(), z37);
                    }
                    if (this.I.m()) {
                        this.I.g().N(96, Boolean.valueOf(z37));
                    }
                }
                if ((j5 & 48379048493056L) != j4) {
                    com.facebook.appevents.c.z0(this.F, zE7);
                }
                if ((j5 & 44014825906178L) != j4) {
                    if (this.G.m()) {
                        z36 = z33;
                    } else {
                        z36 = z33;
                        com.facebook.appevents.c.z0(this.G.l(), z36);
                    }
                    if (this.G.m()) {
                        this.G.g().N(96, Boolean.valueOf(z36));
                    }
                }
                if ((j5 & 43981538852864L) != j4) {
                    if (this.G.m()) {
                        nVar2 = nVar;
                        this.G.g().N(225, nVar2);
                    } else {
                        nVar2 = nVar;
                    }
                    if (this.I.m()) {
                        this.I.g().N(225, nVar2);
                    }
                }
                if ((j5 & 43980466167808L) != j4) {
                    com.facebook.appevents.c.z0(this.H.getRoot(), z24);
                }
                if ((j5 & 45079976747008L) != j4) {
                    if (this.J.m()) {
                        z35 = z22;
                    } else {
                        z35 = z22;
                        com.facebook.appevents.c.z0(this.J.l(), z35);
                    }
                    if (this.J.m()) {
                        this.J.g().N(96, Boolean.valueOf(z35));
                    }
                }
                if ((j5 & 43989055045632L) != j4) {
                    com.facebook.appevents.c.z0(this.K, z10);
                }
                if ((j5 & 43980473499712L) != j4) {
                    kotlin.jvm.internal.m.d(this.V, i11);
                }
                if ((j5 & 43980473499648L) != j4) {
                    int i20 = i6;
                    kotlin.jvm.internal.m.d(this.W, i20);
                    this.P.getClass();
                    this.Q.Z(i20);
                }
                if ((j5 & 43997644980224L) != j4) {
                    kotlin.jvm.internal.m.j0(this.M, f3);
                }
                if ((j5 & 44392781971456L) != j4) {
                    in.swiggy.android.commonsui.bindingadapters.g.w0(this.M, z16, f2, true);
                }
                if ((j5 & 43980465111104L) != j4) {
                    this.O.Z(i7);
                }
                if ((j5 & 46179488380928L) != j4) {
                    boolean z55 = z23;
                    com.facebook.appevents.c.z0(this.R.getRoot(), z55);
                    com.facebook.appevents.c.z0(this.S.getRoot(), z55);
                }
                androidx.databinding.z.i(this.L);
                androidx.databinding.z.i(this.O);
                androidx.databinding.z.i(this.R);
                androidx.databinding.z.i(this.y);
                androidx.databinding.z.i(this.Q);
                androidx.databinding.z.i(this.S);
                androidx.databinding.z.i(this.D);
                androidx.databinding.z.i(this.N);
                androidx.databinding.z.i(this.H);
                androidx.databinding.z.i(this.P);
                if (this.G.g() != null) {
                    androidx.databinding.z.i(this.G.g());
                }
                if (this.I.g() != null) {
                    androidx.databinding.z.i(this.I.g());
                }
                if (this.J.g() != null) {
                    androidx.databinding.z.i(this.J.g());
                }
            }
            z28 = zE12;
            z29 = z27;
            if ((j5 & Long.MIN_VALUE) != j4) {
                z28 = false;
            } else if (zE9) {
                z28 = true;
            }
            if (j45 != j4) {
                if (!z20) {
                    z29 = false;
                }
                if (j45 != j4) {
                    if (z29) {
                        j17 = 33554432;
                    } else {
                        j17 = 16777216;
                    }
                    j6 |= j17;
                }
            } else {
                z29 = false;
            }
            j11 = j5 & 46179490465280L;
            if (j11 != j4) {
                if (z21) {
                    zE13 = true;
                }
                if (j11 != j4) {
                    if (zE13) {
                        j16 = 134217728;
                    } else {
                        j16 = 67108864;
                    }
                    j6 |= j16;
                }
            } else {
                zE13 = false;
            }
            j12 = j5 & 44014825906178L;
            if (j12 != j4) {
                if (!zE4) {
                    z28 = false;
                }
                if (j12 != j4) {
                    if (z28) {
                        j15 = 128;
                    } else {
                        j15 = 64;
                    }
                    j6 |= j15;
                }
            } else {
                z28 = false;
            }
            if ((j6 & 134217728) != j4) {
                if (o0Var != null) {
                    t1VarW4 = o0Var.w4();
                } else {
                    t1VarW4 = null;
                }
                if (t1VarW4 != null) {
                    observableBooleanY3 = t1VarW4.Y3();
                } else {
                    observableBooleanY3 = null;
                }
                R(9, observableBooleanY3);
                if (observableBooleanY3 != null) {
                    zE15 = observableBooleanY3.e();
                } else {
                    zE15 = false;
                }
                z30 = !zE15;
            } else {
                zE13 = zE13;
                z30 = false;
            }
            if ((j6 & 128) != j4) {
                if (o0Var != null) {
                    bVarE4 = o0Var.e4();
                }
                if (bVarE4 != null) {
                    observableBooleanS4 = bVarE4.S3();
                } else {
                    observableBooleanS4 = observableBoolean7;
                }
                R(20, observableBooleanS4);
                if (observableBooleanS4 != null) {
                    zE8 = observableBooleanS4.e();
                }
                z31 = !zE8;
            } else {
                z31 = false;
            }
            bVar = bVarE4;
            if ((j6 & 33554432) != j4) {
                if (o0Var != null) {
                    observableBooleanD6 = o0Var.d5();
                }
                observableBoolean9 = observableBooleanD6;
                R(40, observableBoolean9);
                if (observableBoolean9 != null) {
                    zE11 = observableBoolean9.e();
                }
                z32 = !zE11;
            } else {
                z32 = false;
            }
            if (j12 != j4) {
                if (!z28) {
                    z31 = false;
                }
                z33 = z31;
            } else {
                z33 = false;
            }
            if (j45 != j4) {
                z32 = false;
            } else {
                z32 = false;
            }
            if (r14 != 0) {
                if (!zE13) {
                    z30 = false;
                }
                if (j11 != j4) {
                    if (z30) {
                        j14 = 36028797018963968L;
                    } else {
                        j14 = 18014398509481984L;
                    }
                    j5 |= j14;
                }
            } else {
                z30 = false;
            }
            if ((j5 & 36028797018963968L) != j4) {
                if (o0Var != null) {
                    observableBooleanH4 = o0Var.h4();
                } else {
                    observableBooleanH4 = null;
                }
                R(21, observableBooleanH4);
                if (observableBooleanH4 != null) {
                    zE14 = observableBooleanH4.e();
                } else {
                    zE14 = false;
                }
                z34 = !zE14;
            } else {
                z33 = z33;
                z34 = false;
            }
            j13 = j5 & 46179490465280L;
            if (j13 != j4) {
                z34 = false;
            } else {
                z34 = false;
            }
            if ((j5 & 43980465635328L) != j4) {
                in.swiggy.android.network.interceptors.v.A(this.w, i2);
            }
            if ((j5 & 35184372088832L) != j4) {
                this.y.Z(8);
                this.P.Z(0);
            }
            if ((j5 & 43980465111040L) != j4) {
                this.y.a0(o0Var);
                AppBarLayout appBarLayout3 = this.A;
                appBarLayout3.getClass();
                appBarLayout3.a(fVar2);
                this.D.a0(o0Var);
                this.D.Z(i1Var);
                this.H.Z(bVar);
                if (this.J.m()) {
                    this.J.g().N(225, dVar);
                }
                this.L.Z(kVar);
                com.facebook.appevents.c.o0(this.N.getRoot(), p0Var);
                this.N.Z(cVar);
                this.O.a0(yVar3);
                this.P.a0(o0Var);
                this.Q.a0(yVar3);
                this.R.Z(b2Var);
                this.S.Z(b2Var);
            }
            if ((j5 & 46179488366592L) != j4) {
                com.facebook.appevents.c.z0(this.z, z21);
                com.facebook.appevents.c.z0(this.U, z21);
            }
            if ((j5 & 43980481888256L) != j4) {
                float f10 = i4;
                kotlin.jvm.internal.m.j0(this.z, f10);
                kotlin.jvm.internal.m.j0(this.K, f10);
            }
            if ((j5 & 44049184620672L) != j4) {
                this.A.setBackground(com.google.android.gms.dynamite.f.U(i9));
            }
            if ((j5 & 43980465111056L) != j4) {
                in.swiggy.android.network.interceptors.v.F(this.A, i3);
            }
            if ((j5 & 43980532219904L) != j4) {
                in.swiggy.android.n.a(this.A, z26);
            }
            if ((j5 & 43980465111044L) != j4) {
                appBarLayout = this.A;
                appBarLayout.getClass();
                if (z7) {
                    appBarLayout.setExpanded(true);
                }
            }
            if ((j5 & 43997682729217L) != j4) {
                in.swiggy.android.mvvm.bindingadapters.d.c(this.A, i8, z11, z25, z14);
            }
            if (j13 != j4) {
                com.facebook.appevents.c.z0(this.C, z34);
            }
            if ((j5 & 43980465176576L) != j4) {
                kotlin.jvm.internal.m.e0(this.D.getRoot(), f5);
                kotlin.jvm.internal.m.e0(this.E, f4);
            }
            if ((j5 & 45114336485378L) != j4) {
                z37 = z32;
                com.facebook.appevents.c.z0(this.E, z37);
                if (!this.I.m()) {
                    com.facebook.appevents.c.z0(this.I.l(), z37);
                }
                if (this.I.m()) {
                    this.I.g().N(96, Boolean.valueOf(z37));
                }
            }
            if ((j5 & 48379048493056L) != j4) {
                com.facebook.appevents.c.z0(this.F, zE7);
            }
            if ((j5 & 44014825906178L) != j4) {
                if (this.G.m()) {
                    z36 = z33;
                    com.facebook.appevents.c.z0(this.G.l(), z36);
                } else {
                    z36 = z33;
                }
                if (this.G.m()) {
                    this.G.g().N(96, Boolean.valueOf(z36));
                }
            }
            if ((j5 & 43981538852864L) != j4) {
                if (this.G.m()) {
                    nVar2 = nVar;
                    this.G.g().N(225, nVar2);
                } else {
                    nVar2 = nVar;
                }
                if (this.I.m()) {
                    this.I.g().N(225, nVar2);
                }
            }
            if ((j5 & 43980466167808L) != j4) {
                com.facebook.appevents.c.z0(this.H.getRoot(), z24);
            }
            if ((j5 & 45079976747008L) != j4) {
                if (this.J.m()) {
                    z35 = z22;
                    com.facebook.appevents.c.z0(this.J.l(), z35);
                } else {
                    z35 = z22;
                }
                if (this.J.m()) {
                    this.J.g().N(96, Boolean.valueOf(z35));
                }
            }
            if ((j5 & 43989055045632L) != j4) {
                com.facebook.appevents.c.z0(this.K, z10);
            }
            if ((j5 & 43980473499712L) != j4) {
                kotlin.jvm.internal.m.d(this.V, i11);
            }
            if ((j5 & 43980473499648L) != j4) {
                int i21 = i6;
                kotlin.jvm.internal.m.d(this.W, i21);
                this.P.getClass();
                this.Q.Z(i21);
            }
            if ((j5 & 43997644980224L) != j4) {
                kotlin.jvm.internal.m.j0(this.M, f3);
            }
            if ((j5 & 44392781971456L) != j4) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.M, z16, f2, true);
            }
            if ((j5 & 43980465111104L) != j4) {
                this.O.Z(i7);
            }
            if ((j5 & 46179488380928L) != j4) {
                boolean z56 = z23;
                com.facebook.appevents.c.z0(this.R.getRoot(), z56);
                com.facebook.appevents.c.z0(this.S.getRoot(), z56);
            }
            androidx.databinding.z.i(this.L);
            androidx.databinding.z.i(this.O);
            androidx.databinding.z.i(this.R);
            androidx.databinding.z.i(this.y);
            androidx.databinding.z.i(this.Q);
            androidx.databinding.z.i(this.S);
            androidx.databinding.z.i(this.D);
            androidx.databinding.z.i(this.N);
            androidx.databinding.z.i(this.H);
            androidx.databinding.z.i(this.P);
            if (this.G.g() != null) {
                androidx.databinding.z.i(this.G.g());
            }
            if (this.I.g() != null) {
                androidx.databinding.z.i(this.I.g());
            }
            if (this.J.g() != null) {
                androidx.databinding.z.i(this.J.g());
            }
        }
        z26 = z;
        z25 = z17;
        zE12 = false;
        if ((j6 & 4194304) != j4) {
            z28 = zE12;
            if (kVar != null) {
                observableBoolean10 = kVar.n2;
            } else {
                observableBoolean10 = null;
            }
            z29 = z27;
            R(10, observableBoolean10);
            if (observableBoolean10 != null) {
            }
            if ((j5 & Long.MIN_VALUE) != j4) {
                z28 = false;
            } else if (zE9) {
                z28 = true;
            }
            if (j45 != j4) {
                if (!z20) {
                    z29 = false;
                }
                if (j45 != j4) {
                    if (z29) {
                        j17 = 33554432;
                    } else {
                        j17 = 16777216;
                    }
                    j6 |= j17;
                }
            } else {
                z29 = false;
            }
            j11 = j5 & 46179490465280L;
            if (j11 != j4) {
                if (z21) {
                    zE13 = true;
                }
                if (j11 != j4) {
                    if (zE13) {
                        j16 = 134217728;
                    } else {
                        j16 = 67108864;
                    }
                    j6 |= j16;
                }
            } else {
                zE13 = false;
            }
            j12 = j5 & 44014825906178L;
            if (j12 != j4) {
                if (!zE4) {
                    z28 = false;
                }
                if (j12 != j4) {
                    if (z28) {
                        j15 = 128;
                    } else {
                        j15 = 64;
                    }
                    j6 |= j15;
                }
            } else {
                z28 = false;
            }
            if ((j6 & 134217728) != j4) {
                if (o0Var != null) {
                    t1VarW4 = o0Var.w4();
                } else {
                    t1VarW4 = null;
                }
                if (t1VarW4 != null) {
                    observableBooleanY3 = t1VarW4.Y3();
                } else {
                    observableBooleanY3 = null;
                }
                R(9, observableBooleanY3);
                if (observableBooleanY3 != null) {
                    zE15 = observableBooleanY3.e();
                } else {
                    zE15 = false;
                }
                z30 = !zE15;
            } else {
                zE13 = zE13;
                z30 = false;
            }
            if ((j6 & 128) != j4) {
                if (o0Var != null) {
                    bVarE4 = o0Var.e4();
                }
                if (bVarE4 != null) {
                    observableBooleanS4 = bVarE4.S3();
                } else {
                    observableBooleanS4 = observableBoolean7;
                }
                R(20, observableBooleanS4);
                if (observableBooleanS4 != null) {
                    zE8 = observableBooleanS4.e();
                }
                z31 = !zE8;
            } else {
                z31 = false;
            }
            bVar = bVarE4;
            if ((j6 & 33554432) != j4) {
                if (o0Var != null) {
                    observableBooleanD6 = o0Var.d5();
                }
                observableBoolean9 = observableBooleanD6;
                R(40, observableBoolean9);
                if (observableBoolean9 != null) {
                    zE11 = observableBoolean9.e();
                }
                z32 = !zE11;
            } else {
                z32 = false;
            }
            if (j12 != j4) {
                if (!z28) {
                    z31 = false;
                }
                z33 = z31;
            } else {
                z33 = false;
            }
            if (j45 != j4) {
                z32 = false;
            } else {
                z32 = false;
            }
            if (r14 != 0) {
                if (!zE13) {
                    z30 = false;
                }
                if (j11 != j4) {
                    if (z30) {
                        j14 = 36028797018963968L;
                    } else {
                        j14 = 18014398509481984L;
                    }
                    j5 |= j14;
                }
            } else {
                z30 = false;
            }
            if ((j5 & 36028797018963968L) != j4) {
                if (o0Var != null) {
                    observableBooleanH4 = o0Var.h4();
                } else {
                    observableBooleanH4 = null;
                }
                R(21, observableBooleanH4);
                if (observableBooleanH4 != null) {
                    zE14 = observableBooleanH4.e();
                } else {
                    zE14 = false;
                }
                z34 = !zE14;
            } else {
                z33 = z33;
                z34 = false;
            }
            j13 = j5 & 46179490465280L;
            if (j13 != j4) {
                z34 = false;
            } else {
                z34 = false;
            }
            if ((j5 & 43980465635328L) != j4) {
                in.swiggy.android.network.interceptors.v.A(this.w, i2);
            }
            if ((j5 & 35184372088832L) != j4) {
                this.y.Z(8);
                this.P.Z(0);
            }
            if ((j5 & 43980465111040L) != j4) {
                this.y.a0(o0Var);
                AppBarLayout appBarLayout4 = this.A;
                appBarLayout4.getClass();
                appBarLayout4.a(fVar2);
                this.D.a0(o0Var);
                this.D.Z(i1Var);
                this.H.Z(bVar);
                if (this.J.m()) {
                    this.J.g().N(225, dVar);
                }
                this.L.Z(kVar);
                com.facebook.appevents.c.o0(this.N.getRoot(), p0Var);
                this.N.Z(cVar);
                this.O.a0(yVar3);
                this.P.a0(o0Var);
                this.Q.a0(yVar3);
                this.R.Z(b2Var);
                this.S.Z(b2Var);
            }
            if ((j5 & 46179488366592L) != j4) {
                com.facebook.appevents.c.z0(this.z, z21);
                com.facebook.appevents.c.z0(this.U, z21);
            }
            if ((j5 & 43980481888256L) != j4) {
                float f11 = i4;
                kotlin.jvm.internal.m.j0(this.z, f11);
                kotlin.jvm.internal.m.j0(this.K, f11);
            }
            if ((j5 & 44049184620672L) != j4) {
                this.A.setBackground(com.google.android.gms.dynamite.f.U(i9));
            }
            if ((j5 & 43980465111056L) != j4) {
                in.swiggy.android.network.interceptors.v.F(this.A, i3);
            }
            if ((j5 & 43980532219904L) != j4) {
                in.swiggy.android.n.a(this.A, z26);
            }
            if ((j5 & 43980465111044L) != j4) {
                appBarLayout = this.A;
                appBarLayout.getClass();
                if (z7) {
                    appBarLayout.setExpanded(true);
                }
            }
            if ((j5 & 43997682729217L) != j4) {
                in.swiggy.android.mvvm.bindingadapters.d.c(this.A, i8, z11, z25, z14);
            }
            if (j13 != j4) {
                com.facebook.appevents.c.z0(this.C, z34);
            }
            if ((j5 & 43980465176576L) != j4) {
                kotlin.jvm.internal.m.e0(this.D.getRoot(), f5);
                kotlin.jvm.internal.m.e0(this.E, f4);
            }
            if ((j5 & 45114336485378L) != j4) {
                z37 = z32;
                com.facebook.appevents.c.z0(this.E, z37);
                if (!this.I.m()) {
                    com.facebook.appevents.c.z0(this.I.l(), z37);
                }
                if (this.I.m()) {
                    this.I.g().N(96, Boolean.valueOf(z37));
                }
            }
            if ((j5 & 48379048493056L) != j4) {
                com.facebook.appevents.c.z0(this.F, zE7);
            }
            if ((j5 & 44014825906178L) != j4) {
                if (this.G.m()) {
                    z36 = z33;
                    com.facebook.appevents.c.z0(this.G.l(), z36);
                } else {
                    z36 = z33;
                }
                if (this.G.m()) {
                    this.G.g().N(96, Boolean.valueOf(z36));
                }
            }
            if ((j5 & 43981538852864L) != j4) {
                if (this.G.m()) {
                    nVar2 = nVar;
                    this.G.g().N(225, nVar2);
                } else {
                    nVar2 = nVar;
                }
                if (this.I.m()) {
                    this.I.g().N(225, nVar2);
                }
            }
            if ((j5 & 43980466167808L) != j4) {
                com.facebook.appevents.c.z0(this.H.getRoot(), z24);
            }
            if ((j5 & 45079976747008L) != j4) {
                if (this.J.m()) {
                    z35 = z22;
                    com.facebook.appevents.c.z0(this.J.l(), z35);
                } else {
                    z35 = z22;
                }
                if (this.J.m()) {
                    this.J.g().N(96, Boolean.valueOf(z35));
                }
            }
            if ((j5 & 43989055045632L) != j4) {
                com.facebook.appevents.c.z0(this.K, z10);
            }
            if ((j5 & 43980473499712L) != j4) {
                kotlin.jvm.internal.m.d(this.V, i11);
            }
            if ((j5 & 43980473499648L) != j4) {
                int i22 = i6;
                kotlin.jvm.internal.m.d(this.W, i22);
                this.P.getClass();
                this.Q.Z(i22);
            }
            if ((j5 & 43997644980224L) != j4) {
                kotlin.jvm.internal.m.j0(this.M, f3);
            }
            if ((j5 & 44392781971456L) != j4) {
                in.swiggy.android.commonsui.bindingadapters.g.w0(this.M, z16, f2, true);
            }
            if ((j5 & 43980465111104L) != j4) {
                this.O.Z(i7);
            }
            if ((j5 & 46179488380928L) != j4) {
                boolean z57 = z23;
                com.facebook.appevents.c.z0(this.R.getRoot(), z57);
                com.facebook.appevents.c.z0(this.S.getRoot(), z57);
            }
            androidx.databinding.z.i(this.L);
            androidx.databinding.z.i(this.O);
            androidx.databinding.z.i(this.R);
            androidx.databinding.z.i(this.y);
            androidx.databinding.z.i(this.Q);
            androidx.databinding.z.i(this.S);
            androidx.databinding.z.i(this.D);
            androidx.databinding.z.i(this.N);
            androidx.databinding.z.i(this.H);
            androidx.databinding.z.i(this.P);
            if (this.G.g() != null) {
                androidx.databinding.z.i(this.G.g());
            }
            if (this.I.g() != null) {
                androidx.databinding.z.i(this.I.g());
            }
            if (this.J.g() != null) {
                androidx.databinding.z.i(this.J.g());
            }
        }
        z28 = zE12;
        z29 = z27;
        if ((j5 & Long.MIN_VALUE) != j4) {
            z28 = false;
        } else if (zE9) {
            z28 = true;
        }
        if (j45 != j4) {
            if (!z20) {
                z29 = false;
            }
            if (j45 != j4) {
                if (z29) {
                    j17 = 33554432;
                } else {
                    j17 = 16777216;
                }
                j6 |= j17;
            }
        } else {
            z29 = false;
        }
        j11 = j5 & 46179490465280L;
        if (j11 != j4) {
            if (z21) {
                zE13 = true;
            }
            if (j11 != j4) {
                if (zE13) {
                    j16 = 134217728;
                } else {
                    j16 = 67108864;
                }
                j6 |= j16;
            }
        } else {
            zE13 = false;
        }
        j12 = j5 & 44014825906178L;
        if (j12 != j4) {
            if (!zE4) {
                z28 = false;
            }
            if (j12 != j4) {
                if (z28) {
                    j15 = 128;
                } else {
                    j15 = 64;
                }
                j6 |= j15;
            }
        } else {
            z28 = false;
        }
        if ((j6 & 134217728) != j4) {
            if (o0Var != null) {
                t1VarW4 = o0Var.w4();
            } else {
                t1VarW4 = null;
            }
            if (t1VarW4 != null) {
                observableBooleanY3 = t1VarW4.Y3();
            } else {
                observableBooleanY3 = null;
            }
            R(9, observableBooleanY3);
            if (observableBooleanY3 != null) {
                zE15 = observableBooleanY3.e();
            } else {
                zE15 = false;
            }
            z30 = !zE15;
        } else {
            zE13 = zE13;
            z30 = false;
        }
        if ((j6 & 128) != j4) {
            if (o0Var != null) {
                bVarE4 = o0Var.e4();
            }
            if (bVarE4 != null) {
                observableBooleanS4 = bVarE4.S3();
            } else {
                observableBooleanS4 = observableBoolean7;
            }
            R(20, observableBooleanS4);
            if (observableBooleanS4 != null) {
                zE8 = observableBooleanS4.e();
            }
            z31 = !zE8;
        } else {
            z31 = false;
        }
        bVar = bVarE4;
        if ((j6 & 33554432) != j4) {
            if (o0Var != null) {
                observableBooleanD6 = o0Var.d5();
            }
            observableBoolean9 = observableBooleanD6;
            R(40, observableBoolean9);
            if (observableBoolean9 != null) {
                zE11 = observableBoolean9.e();
            }
            z32 = !zE11;
        } else {
            z32 = false;
        }
        if (j12 != j4) {
            if (!z28) {
                z31 = false;
            }
            z33 = z31;
        } else {
            z33 = false;
        }
        if (j45 != j4) {
            z32 = false;
        } else {
            z32 = false;
        }
        if (r14 != 0) {
            if (!zE13) {
                z30 = false;
            }
            if (j11 != j4) {
                if (z30) {
                    j14 = 36028797018963968L;
                } else {
                    j14 = 18014398509481984L;
                }
                j5 |= j14;
            }
        } else {
            z30 = false;
        }
        if ((j5 & 36028797018963968L) != j4) {
            if (o0Var != null) {
                observableBooleanH4 = o0Var.h4();
            } else {
                observableBooleanH4 = null;
            }
            R(21, observableBooleanH4);
            if (observableBooleanH4 != null) {
                zE14 = observableBooleanH4.e();
            } else {
                zE14 = false;
            }
            z34 = !zE14;
        } else {
            z33 = z33;
            z34 = false;
        }
        j13 = j5 & 46179490465280L;
        if (j13 != j4) {
            z34 = false;
        } else {
            z34 = false;
        }
        if ((j5 & 43980465635328L) != j4) {
            in.swiggy.android.network.interceptors.v.A(this.w, i2);
        }
        if ((j5 & 35184372088832L) != j4) {
            this.y.Z(8);
            this.P.Z(0);
        }
        if ((j5 & 43980465111040L) != j4) {
            this.y.a0(o0Var);
            AppBarLayout appBarLayout5 = this.A;
            appBarLayout5.getClass();
            appBarLayout5.a(fVar2);
            this.D.a0(o0Var);
            this.D.Z(i1Var);
            this.H.Z(bVar);
            if (this.J.m()) {
                this.J.g().N(225, dVar);
            }
            this.L.Z(kVar);
            com.facebook.appevents.c.o0(this.N.getRoot(), p0Var);
            this.N.Z(cVar);
            this.O.a0(yVar3);
            this.P.a0(o0Var);
            this.Q.a0(yVar3);
            this.R.Z(b2Var);
            this.S.Z(b2Var);
        }
        if ((j5 & 46179488366592L) != j4) {
            com.facebook.appevents.c.z0(this.z, z21);
            com.facebook.appevents.c.z0(this.U, z21);
        }
        if ((j5 & 43980481888256L) != j4) {
            float f12 = i4;
            kotlin.jvm.internal.m.j0(this.z, f12);
            kotlin.jvm.internal.m.j0(this.K, f12);
        }
        if ((j5 & 44049184620672L) != j4) {
            this.A.setBackground(com.google.android.gms.dynamite.f.U(i9));
        }
        if ((j5 & 43980465111056L) != j4) {
            in.swiggy.android.network.interceptors.v.F(this.A, i3);
        }
        if ((j5 & 43980532219904L) != j4) {
            in.swiggy.android.n.a(this.A, z26);
        }
        if ((j5 & 43980465111044L) != j4) {
            appBarLayout = this.A;
            appBarLayout.getClass();
            if (z7) {
                appBarLayout.setExpanded(true);
            }
        }
        if ((j5 & 43997682729217L) != j4) {
            in.swiggy.android.mvvm.bindingadapters.d.c(this.A, i8, z11, z25, z14);
        }
        if (j13 != j4) {
            com.facebook.appevents.c.z0(this.C, z34);
        }
        if ((j5 & 43980465176576L) != j4) {
            kotlin.jvm.internal.m.e0(this.D.getRoot(), f5);
            kotlin.jvm.internal.m.e0(this.E, f4);
        }
        if ((j5 & 45114336485378L) != j4) {
            z37 = z32;
            com.facebook.appevents.c.z0(this.E, z37);
            if (!this.I.m()) {
                com.facebook.appevents.c.z0(this.I.l(), z37);
            }
            if (this.I.m()) {
                this.I.g().N(96, Boolean.valueOf(z37));
            }
        }
        if ((j5 & 48379048493056L) != j4) {
            com.facebook.appevents.c.z0(this.F, zE7);
        }
        if ((j5 & 44014825906178L) != j4) {
            if (this.G.m()) {
                z36 = z33;
                com.facebook.appevents.c.z0(this.G.l(), z36);
            } else {
                z36 = z33;
            }
            if (this.G.m()) {
                this.G.g().N(96, Boolean.valueOf(z36));
            }
        }
        if ((j5 & 43981538852864L) != j4) {
            if (this.G.m()) {
                nVar2 = nVar;
                this.G.g().N(225, nVar2);
            } else {
                nVar2 = nVar;
            }
            if (this.I.m()) {
                this.I.g().N(225, nVar2);
            }
        }
        if ((j5 & 43980466167808L) != j4) {
            com.facebook.appevents.c.z0(this.H.getRoot(), z24);
        }
        if ((j5 & 45079976747008L) != j4) {
            if (this.J.m()) {
                z35 = z22;
                com.facebook.appevents.c.z0(this.J.l(), z35);
            } else {
                z35 = z22;
            }
            if (this.J.m()) {
                this.J.g().N(96, Boolean.valueOf(z35));
            }
        }
        if ((j5 & 43989055045632L) != j4) {
            com.facebook.appevents.c.z0(this.K, z10);
        }
        if ((j5 & 43980473499712L) != j4) {
            kotlin.jvm.internal.m.d(this.V, i11);
        }
        if ((j5 & 43980473499648L) != j4) {
            int i23 = i6;
            kotlin.jvm.internal.m.d(this.W, i23);
            this.P.getClass();
            this.Q.Z(i23);
        }
        if ((j5 & 43997644980224L) != j4) {
            kotlin.jvm.internal.m.j0(this.M, f3);
        }
        if ((j5 & 44392781971456L) != j4) {
            in.swiggy.android.commonsui.bindingadapters.g.w0(this.M, z16, f2, true);
        }
        if ((j5 & 43980465111104L) != j4) {
            this.O.Z(i7);
        }
        if ((j5 & 46179488380928L) != j4) {
            boolean z58 = z23;
            com.facebook.appevents.c.z0(this.R.getRoot(), z58);
            com.facebook.appevents.c.z0(this.S.getRoot(), z58);
        }
        androidx.databinding.z.i(this.L);
        androidx.databinding.z.i(this.O);
        androidx.databinding.z.i(this.R);
        androidx.databinding.z.i(this.y);
        androidx.databinding.z.i(this.Q);
        androidx.databinding.z.i(this.S);
        androidx.databinding.z.i(this.D);
        androidx.databinding.z.i(this.N);
        androidx.databinding.z.i(this.H);
        androidx.databinding.z.i(this.P);
        if (this.G.g() != null) {
            androidx.databinding.z.i(this.G.g());
        }
        if (this.I.g() != null) {
            androidx.databinding.z.i(this.I.g());
        }
        if (this.J.g() != null) {
            androidx.databinding.z.i(this.J.g());
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            if (this.Y == 0 && this.Z == 0) {
                return this.L.p() || this.O.p() || this.R.p() || this.y.p() || this.Q.p() || this.S.p() || this.D.p() || this.N.p() || this.H.p() || this.P.p();
            }
            return true;
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.Y = 35184372088832L;
            this.Z = 0L;
        }
        this.L.t();
        this.O.t();
        this.R.t();
        this.y.t();
        this.Q.t();
        this.S.t();
        this.D.t();
        this.N.t();
        this.H.t();
        this.P.t();
        C();
    }
}
