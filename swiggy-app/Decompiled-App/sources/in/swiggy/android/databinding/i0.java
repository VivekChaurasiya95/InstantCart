package in.swiggy.android.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.appsflyer.attribution.RequestError;
import com.google.mlkit.genai.common.GenAiException;
import com.google.mlkit.vision.common.InputImage;
import in.swiggy.android.commonapp.databinding.m7;
import in.swiggy.android.commonapp.databinding.n2;
import in.swiggy.android.commonapp.databinding.v2;
import in.swiggy.android.commonapp.databinding.x2;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.ContextualTriggerView;
import in.swiggy.android.view.SwiggySwipeRefreshLayout;
import in.swiggy.android.view.SwiggyToolbar;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
public final class i0 extends androidx.databinding.z {
    public static final SparseIntArray A1;
    public static final androidx.work.impl.model.z y1;
    public final SwiggyToolbar A;
    public final FrameLayout A0;
    public final in.swiggy.android.commonapp.databinding.x0 B;
    public final androidx.compose.runtime.internal.b C;
    public final SwiggySwipeRefreshLayout C0;
    public final View D;
    public final ContextualTriggerView E;
    public final View F;
    public final FrameLayout G;
    public final FrameLayout H;
    public final in.swiggy.android.foodcartcommons.databinding.a I;
    public final RelativeLayout J;
    public final AppCompatImageView K;
    public final AppCompatImageView L;
    public final AppCompatImageView M;
    public final AppCompatImageView N;
    public final AppCompatImageView O;
    public final SwiggyCommonRecyclerView P;
    public final n2 Q;
    public final in.swiggy.android.commonapp.databinding.m2 R;
    public final in.swiggy.android.lottieloader.databinding.a S;
    public final androidx.compose.runtime.internal.b T;
    public final ConstraintLayout U;
    public final ConstraintLayout V;
    public final ConstraintLayout W;
    public final View X;
    public final v2 Y;
    public final x2 Z;
    public final View c0;
    public final DlsTextView c1;
    public final FrameLayout e1;
    public in.swiggy.android.feature.landing.viewmodel.u g1;
    public final m7 p0;
    public long p1;
    public final View w;
    public final ComposeView x;
    public long x1;
    public final ComposeView y;
    public final ComposeView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(39);
        y1 = zVar;
        zVar.Q(0, new String[]{"home_loading_shimmer_layout", "lottie_loader_layout", "home_shimmer_discovery", "food_cart_crouton_wrapper"}, new int[]{27, 28, 29, 30}, new int[]{in.swiggy.android.commonapp.i.home_loading_shimmer_layout, in.swiggy.android.lottieloader.n.lottie_loader_layout, in.swiggy.android.commonapp.i.home_shimmer_discovery, in.swiggy.android.foodcartcommons.d.food_cart_crouton_wrapper});
        zVar.Q(10, new String[]{"header_home_discovery"}, new int[]{26}, new int[]{in.swiggy.android.commonapp.i.header_home_discovery});
        zVar.Q(11, new String[]{"header_location_selection_home_discovery"}, new int[]{25}, new int[]{in.swiggy.android.commonapp.i.header_location_selection_home_discovery});
        zVar.Q(21, new String[]{"swiggy_one_plan_selection_v2_sticky_layout"}, new int[]{31}, new int[]{in.swiggy.android.commonapp.i.swiggy_one_plan_selection_v2_sticky_layout});
        zVar.Q(22, new String[]{"discovery_facet_bar"}, new int[]{32}, new int[]{in.swiggy.android.commonapp.i.discovery_facet_bar});
        SparseIntArray sparseIntArray = new SparseIntArray();
        A1 = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.s.matchHourFloaty_view_stub, 16);
        sparseIntArray.put(in.swiggy.android.s.default_error_layout, 18);
        sparseIntArray.put(in.swiggy.android.s.address_tool_tip_anchor, 33);
        sparseIntArray.put(in.swiggy.android.s.new_toolbar_container_scrolled, 34);
        sparseIntArray.put(in.swiggy.android.s.new_toolbar_container, 35);
        sparseIntArray.put(in.swiggy.android.s.shadow_view, 36);
        sparseIntArray.put(in.swiggy.android.s.headers_barrier, 37);
        sparseIntArray.put(in.swiggy.android.s.aip_restaurant_closing_pill, 38);
    }

    public i0(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 39, y1, A1);
        View view2 = (View) objArrX[33];
        ComposeView composeView = (ComposeView) objArrX[38];
        ComposeView composeView2 = (ComposeView) objArrX[23];
        LinearLayout linearLayout = (LinearLayout) objArrX[21];
        ComposeView composeView3 = (ComposeView) objArrX[24];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[11];
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) objArrX[13];
        in.swiggy.android.commonapp.databinding.x0 x0Var = (in.swiggy.android.commonapp.databinding.x0) objArrX[32];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[18]);
        View view3 = (View) objArrX[20];
        ContextualTriggerView contextualTriggerView = (ContextualTriggerView) objArrX[15];
        View view4 = (View) objArrX[7];
        FrameLayout frameLayout = (FrameLayout) objArrX[17];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[22];
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[30];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[3];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[12];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[8];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[9];
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrX[6];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        n2 n2Var = (n2) objArrX[25];
        in.swiggy.android.commonapp.databinding.m2 m2Var = (in.swiggy.android.commonapp.databinding.m2) objArrX[26];
        in.swiggy.android.lottieloader.databinding.a aVar2 = (in.swiggy.android.lottieloader.databinding.a) objArrX[28];
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[16]);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrX[35];
        ConstraintLayout constraintLayout3 = (ConstraintLayout) objArrX[34];
        ConstraintLayout constraintLayout4 = (ConstraintLayout) objArrX[0];
        View view5 = (View) objArrX[36];
        v2 v2Var = (v2) objArrX[27];
        x2 x2Var = (x2) objArrX[29];
        View view6 = (View) objArrX[14];
        m7 m7Var = (m7) objArrX[31];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[19];
        SwiggySwipeRefreshLayout swiggySwipeRefreshLayout = (SwiggySwipeRefreshLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[5];
        FrameLayout frameLayout4 = (FrameLayout) objArrX[10];
        super(50, view, gVar);
        this.w = view2;
        this.x = composeView;
        this.y = composeView2;
        this.z = composeView3;
        this.A = swiggyToolbar;
        this.B = x0Var;
        this.C = bVar;
        this.D = view3;
        this.E = contextualTriggerView;
        this.F = view4;
        this.G = frameLayout;
        this.H = frameLayout2;
        this.I = aVar;
        this.J = relativeLayout;
        this.K = appCompatImageView;
        this.L = appCompatImageView2;
        this.M = appCompatImageView3;
        this.N = appCompatImageView4;
        this.O = appCompatImageView5;
        this.P = swiggyCommonRecyclerView;
        this.Q = n2Var;
        this.R = m2Var;
        this.S = aVar2;
        this.T = bVar2;
        this.U = constraintLayout2;
        this.V = constraintLayout3;
        this.W = constraintLayout4;
        this.X = view5;
        this.Y = v2Var;
        this.Z = x2Var;
        this.c0 = view6;
        this.p0 = m7Var;
        this.A0 = frameLayout3;
        this.C0 = swiggySwipeRefreshLayout;
        this.c1 = dlsTextView;
        this.e1 = frameLayout4;
        this.p1 = -1L;
        this.x1 = -1L;
        composeView2.setTag(null);
        linearLayout.setTag(null);
        composeView3.setTag(null);
        constraintLayout.setTag(null);
        swiggyToolbar.setTag(null);
        if (x0Var != null) {
            x0Var.f10148k = this;
        }
        bVar.f6555e = this;
        view3.setTag(null);
        contextualTriggerView.setTag(null);
        view4.setTag(null);
        frameLayout.setTag(null);
        frameLayout2.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        relativeLayout.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        appCompatImageView4.setTag(null);
        appCompatImageView5.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
        if (n2Var != null) {
            n2Var.f10148k = this;
        }
        if (m2Var != null) {
            m2Var.f10148k = this;
        }
        if (aVar2 != null) {
            aVar2.f10148k = this;
        }
        bVar2.f6555e = this;
        constraintLayout4.setTag(null);
        if (v2Var != null) {
            v2Var.f10148k = this;
        }
        if (x2Var != null) {
            x2Var.f10148k = this;
        }
        view6.setTag(null);
        if (m7Var != null) {
            m7Var.f10148k = this;
        }
        frameLayout3.setTag(null);
        swiggySwipeRefreshLayout.setTag(null);
        dlsTextView.setTag(null);
        frameLayout4.setTag(null);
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
                    this.p1 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 256;
                    break;
                }
                return true;
            case 9:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 512;
                    break;
                }
                return true;
            case 10:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= FileUtils.ONE_KB;
                    break;
                }
                return true;
            case 11:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 2048;
                    break;
                }
                return true;
            case 12:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 4096;
                    break;
                }
                return true;
            case 13:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 8192;
                    break;
                }
                return true;
            case 14:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 16384;
                    break;
                }
                return true;
            case 15:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 32768;
                    break;
                }
                return true;
            case 16:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 65536;
                    break;
                }
                return true;
            case 17:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 131072;
                    break;
                }
                return true;
            case 18:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 262144;
                    break;
                }
                return true;
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 524288;
                    break;
                }
                return true;
            case 20:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= FileUtils.ONE_MB;
                    break;
                }
                return true;
            case 21:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 2097152;
                    break;
                }
                return true;
            case 22:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 4194304;
                    break;
                }
                return true;
            case 23:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 8388608;
                    break;
                }
                return true;
            case 24:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 16777216;
                    break;
                }
                return true;
            case 25:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 33554432;
                    break;
                }
                return true;
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 536870912;
                    break;
                }
                return true;
            case 30:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= FileUtils.ONE_GB;
                    break;
                }
                return true;
            case 31:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 2147483648L;
                    break;
                }
                return true;
            case 32:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 4294967296L;
                    break;
                }
                return true;
            case 33:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 8589934592L;
                    break;
                }
                return true;
            case 34:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 17179869184L;
                    break;
                }
                return true;
            case InputImage.IMAGE_FORMAT_YUV_420_888 /* 35 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 34359738368L;
                    break;
                }
                return true;
            case 36:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 68719476736L;
                    break;
                }
                return true;
            case 37:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 137438953472L;
                    break;
                }
                return true;
            case 38:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 274877906944L;
                    break;
                }
                return true;
            case 39:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 549755813888L;
                    break;
                }
                return true;
            case 40:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= FileUtils.ONE_TB;
                    break;
                }
                return true;
            case RequestError.NO_DEV_KEY /* 41 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 2199023255552L;
                    break;
                }
                return true;
            case 42:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 4398046511104L;
                    break;
                }
                return true;
            case 43:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 8796093022208L;
                    break;
                }
                return true;
            case 44:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 17592186044416L;
                    break;
                }
                return true;
            case 45:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 35184372088832L;
                    break;
                }
                return true;
            case 46:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 70368744177664L;
                    break;
                }
                return true;
            case 47:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 140737488355328L;
                    break;
                }
                return true;
            case SkeinParameters.PARAM_TYPE_MESSAGE /* 48 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 281474976710656L;
                    break;
                }
                return true;
            case 49:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.p1 |= 562949953421312L;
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
        this.Q.J(lifecycleOwner);
        this.R.J(lifecycleOwner);
        this.Y.J(lifecycleOwner);
        this.S.J(lifecycleOwner);
        this.Z.J(lifecycleOwner);
        this.I.J(lifecycleOwner);
        this.p0.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.feature.landing.viewmodel.u uVar = (in.swiggy.android.feature.landing.viewmodel.u) obj;
        R(3, uVar);
        this.g1 = uVar;
        synchronized (this) {
            this.p1 |= 8;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x027f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0035  */
    /* JADX WARN: Code duplicated, block: B:238:0x03ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:240:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:243:0x0402 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:244:0x0404  */
    /* JADX WARN: Code duplicated, block: B:246:0x0409  */
    /* JADX WARN: Code duplicated, block: B:249:0x0417  */
    /* JADX WARN: Code duplicated, block: B:251:0x0424 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0426  */
    /* JADX WARN: Code duplicated, block: B:254:0x042b  */
    /* JADX WARN: Code duplicated, block: B:257:0x0439 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:258:0x043b  */
    /* JADX WARN: Code duplicated, block: B:260:0x0440  */
    /* JADX WARN: Code duplicated, block: B:265:0x0453  */
    /* JADX WARN: Code duplicated, block: B:267:0x0457  */
    /* JADX WARN: Code duplicated, block: B:269:0x045c  */
    /* JADX WARN: Code duplicated, block: B:272:0x0466  */
    /* JADX WARN: Code duplicated, block: B:273:0x046b  */
    /* JADX WARN: Code duplicated, block: B:277:0x047b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:278:0x047d  */
    /* JADX WARN: Code duplicated, block: B:280:0x0482  */
    /* JADX WARN: Code duplicated, block: B:283:0x048c  */
    /* JADX WARN: Code duplicated, block: B:284:0x0491  */
    /* JADX WARN: Code duplicated, block: B:288:0x049f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:289:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:291:0x04a6  */
    /* JADX WARN: Code duplicated, block: B:294:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:295:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:299:0x04c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:300:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:302:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:304:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:307:0x04e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:308:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:310:0x04e9  */
    /* JADX WARN: Code duplicated, block: B:313:0x04f3  */
    /* JADX WARN: Code duplicated, block: B:314:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x0506 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x0508  */
    /* JADX WARN: Code duplicated, block: B:320:0x050d  */
    /* JADX WARN: Code duplicated, block: B:323:0x0513  */
    /* JADX WARN: Code duplicated, block: B:325:0x051a  */
    /* JADX WARN: Code duplicated, block: B:328:0x052a  */
    /* JADX WARN: Code duplicated, block: B:329:0x052f  */
    /* JADX WARN: Code duplicated, block: B:331:0x0532  */
    /* JADX WARN: Code duplicated, block: B:333:0x0539  */
    /* JADX WARN: Code duplicated, block: B:336:0x054a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x054c  */
    /* JADX WARN: Code duplicated, block: B:339:0x0553  */
    /* JADX WARN: Code duplicated, block: B:342:0x055d  */
    /* JADX WARN: Code duplicated, block: B:343:0x0562  */
    /* JADX WARN: Code duplicated, block: B:347:0x0570 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:348:0x0572  */
    /* JADX WARN: Code duplicated, block: B:350:0x057b  */
    /* JADX WARN: Code duplicated, block: B:353:0x0588  */
    /* JADX WARN: Code duplicated, block: B:355:0x058f  */
    /* JADX WARN: Code duplicated, block: B:358:0x05a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:359:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:361:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:364:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:365:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:369:0x05c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:370:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:372:0x05ce  */
    /* JADX WARN: Code duplicated, block: B:375:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:376:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:378:0x05e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:379:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:381:0x05e7  */
    /* JADX WARN: Code duplicated, block: B:384:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:385:0x05f0 A[PHI: r29
  0x05f0: PHI (r29v11 long) = (r29v10 long), (r29v19 long) binds: [B:368:0x05c5, B:382:0x05ea] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:388:0x05fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:389:0x05fe  */
    /* JADX WARN: Code duplicated, block: B:391:0x0603  */
    /* JADX WARN: Code duplicated, block: B:394:0x060d  */
    /* JADX WARN: Code duplicated, block: B:395:0x0612  */
    /* JADX WARN: Code duplicated, block: B:399:0x0622 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:400:0x0624  */
    /* JADX WARN: Code duplicated, block: B:402:0x0629  */
    /* JADX WARN: Code duplicated, block: B:405:0x0633  */
    /* JADX WARN: Code duplicated, block: B:407:0x063c  */
    /* JADX WARN: Code duplicated, block: B:409:0x0640  */
    /* JADX WARN: Code duplicated, block: B:410:0x0642  */
    /* JADX WARN: Code duplicated, block: B:412:0x0645 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:413:0x0647  */
    /* JADX WARN: Code duplicated, block: B:416:0x0655  */
    /* JADX WARN: Code duplicated, block: B:417:0x0658  */
    /* JADX WARN: Code duplicated, block: B:420:0x066a  */
    /* JADX WARN: Code duplicated, block: B:422:0x066e  */
    /* JADX WARN: Code duplicated, block: B:424:0x0673  */
    /* JADX WARN: Code duplicated, block: B:427:0x067d  */
    /* JADX WARN: Code duplicated, block: B:428:0x0682  */
    /* JADX WARN: Code duplicated, block: B:432:0x0692 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:433:0x0694  */
    /* JADX WARN: Code duplicated, block: B:434:0x0699  */
    /* JADX WARN: Code duplicated, block: B:437:0x06a8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:438:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:440:0x06af  */
    /* JADX WARN: Code duplicated, block: B:443:0x06b9  */
    /* JADX WARN: Code duplicated, block: B:444:0x06be  */
    /* JADX WARN: Code duplicated, block: B:446:0x06c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:447:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:449:0x06c8  */
    /* JADX WARN: Code duplicated, block: B:452:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:453:0x06d0  */
    /* JADX WARN: Code duplicated, block: B:457:0x06e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:458:0x06e2  */
    /* JADX WARN: Code duplicated, block: B:460:0x06e7  */
    /* JADX WARN: Code duplicated, block: B:463:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:464:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:466:0x06f9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:467:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:470:0x0703  */
    /* JADX WARN: Code duplicated, block: B:471:0x0706  */
    /* JADX WARN: Code duplicated, block: B:472:0x070c  */
    /* JADX WARN: Code duplicated, block: B:475:0x0722  */
    /* JADX WARN: Code duplicated, block: B:477:0x0726  */
    /* JADX WARN: Code duplicated, block: B:478:0x0729  */
    /* JADX WARN: Code duplicated, block: B:481:0x0732  */
    /* JADX WARN: Code duplicated, block: B:482:0x0737  */
    /* JADX WARN: Code duplicated, block: B:486:0x0745 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:487:0x0747  */
    /* JADX WARN: Code duplicated, block: B:488:0x074c  */
    /* JADX WARN: Code duplicated, block: B:490:0x0750  */
    /* JADX WARN: Code duplicated, block: B:492:0x0757  */
    /* JADX WARN: Code duplicated, block: B:495:0x0761  */
    /* JADX WARN: Code duplicated, block: B:497:0x07e6  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v64 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v27, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v30, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r11v41 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r25v0 */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v4 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v127, types: [in.swiggy.android.view.ContextualTriggerView] */
    /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r2v212 */
    /* JADX WARN: Type inference failed for: r2v213 */
    /* JADX WARN: Type inference failed for: r2v227 */
    /* JADX WARN: Type inference failed for: r2v228, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v234 */
    /* JADX WARN: Type inference failed for: r2v235, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v241 */
    /* JADX WARN: Type inference failed for: r2v242, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v248 */
    /* JADX WARN: Type inference failed for: r2v249, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v252 */
    /* JADX WARN: Type inference failed for: r2v253, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v257 */
    /* JADX WARN: Type inference failed for: r2v262 */
    /* JADX WARN: Type inference failed for: r2v263, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v272, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v278, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v283 */
    /* JADX WARN: Type inference failed for: r2v284, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v292 */
    /* JADX WARN: Type inference failed for: r2v293, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v296 */
    /* JADX WARN: Type inference failed for: r2v297, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v305 */
    /* JADX WARN: Type inference failed for: r2v306, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r2v316 */
    /* JADX WARN: Type inference failed for: r2v317, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v322 */
    /* JADX WARN: Type inference failed for: r2v323, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v337 */
    /* JADX WARN: Type inference failed for: r2v338, types: [java.lang.Float] */
    /* JADX WARN: Type inference failed for: r2v344, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v351 */
    /* JADX WARN: Type inference failed for: r2v352, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v361 */
    /* JADX WARN: Type inference failed for: r2v362, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r2v368 */
    /* JADX WARN: Type inference failed for: r2v369, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r2v375 */
    /* JADX WARN: Type inference failed for: r2v376 */
    /* JADX WARN: Type inference failed for: r2v378 */
    /* JADX WARN: Type inference failed for: r2v379 */
    /* JADX WARN: Type inference failed for: r2v380 */
    /* JADX WARN: Type inference failed for: r2v381 */
    /* JADX WARN: Type inference failed for: r2v382 */
    /* JADX WARN: Type inference failed for: r2v383 */
    /* JADX WARN: Type inference failed for: r2v384 */
    /* JADX WARN: Type inference failed for: r2v385 */
    /* JADX WARN: Type inference failed for: r2v386 */
    /* JADX WARN: Type inference failed for: r2v387 */
    /* JADX WARN: Type inference failed for: r2v388 */
    /* JADX WARN: Type inference failed for: r2v389 */
    /* JADX WARN: Type inference failed for: r2v390 */
    /* JADX WARN: Type inference failed for: r2v391 */
    /* JADX WARN: Type inference failed for: r2v392 */
    /* JADX WARN: Type inference failed for: r2v393 */
    /* JADX WARN: Type inference failed for: r2v394 */
    /* JADX WARN: Type inference failed for: r2v395 */
    /* JADX WARN: Type inference failed for: r2v396 */
    /* JADX WARN: Type inference failed for: r2v397 */
    /* JADX WARN: Type inference failed for: r2v85, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v10 */
    /* JADX WARN: Type inference failed for: r30v11 */
    /* JADX WARN: Type inference failed for: r30v12 */
    /* JADX WARN: Type inference failed for: r30v13 */
    /* JADX WARN: Type inference failed for: r30v14 */
    /* JADX WARN: Type inference failed for: r30v7 */
    /* JADX WARN: Type inference failed for: r30v8 */
    /* JADX WARN: Type inference failed for: r30v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v110, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v113 */
    /* JADX WARN: Type inference failed for: r3v114, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v119 */
    /* JADX WARN: Type inference failed for: r3v120, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v125 */
    /* JADX WARN: Type inference failed for: r3v126, types: [androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v131 */
    /* JADX WARN: Type inference failed for: r3v132, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v139 */
    /* JADX WARN: Type inference failed for: r3v140, types: [androidx.databinding.q] */
    /* JADX WARN: Type inference failed for: r3v142 */
    /* JADX WARN: Type inference failed for: r3v143, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v145 */
    /* JADX WARN: Type inference failed for: r3v146, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v148 */
    /* JADX WARN: Type inference failed for: r3v149, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v16, types: [java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v166 */
    /* JADX WARN: Type inference failed for: r3v167, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v172 */
    /* JADX WARN: Type inference failed for: r3v173, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v177, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v180 */
    /* JADX WARN: Type inference failed for: r3v181, types: [androidx.databinding.ObservableField, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v183 */
    /* JADX WARN: Type inference failed for: r3v184, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r3v188 */
    /* JADX WARN: Type inference failed for: r3v189 */
    /* JADX WARN: Type inference failed for: r3v190 */
    /* JADX WARN: Type inference failed for: r3v191 */
    /* JADX WARN: Type inference failed for: r3v192 */
    /* JADX WARN: Type inference failed for: r3v193 */
    /* JADX WARN: Type inference failed for: r3v194 */
    /* JADX WARN: Type inference failed for: r3v195 */
    /* JADX WARN: Type inference failed for: r3v196 */
    /* JADX WARN: Type inference failed for: r3v197 */
    /* JADX WARN: Type inference failed for: r3v198 */
    /* JADX WARN: Type inference failed for: r3v199 */
    /* JADX WARN: Type inference failed for: r3v200 */
    /* JADX WARN: Type inference failed for: r3v201 */
    /* JADX WARN: Type inference failed for: r3v202 */
    /* JADX WARN: Type inference failed for: r3v203 */
    /* JADX WARN: Type inference failed for: r3v204 */
    /* JADX WARN: Type inference failed for: r3v205 */
    /* JADX WARN: Type inference failed for: r3v206 */
    /* JADX WARN: Type inference failed for: r3v26, types: [in.swiggy.android.contextualtriggerkit.models.a] */
    /* JADX WARN: Type inference failed for: r3v28, types: [in.swiggy.android.view.ContextualTriggerView] */
    /* JADX WARN: Type inference failed for: r3v60 */
    /* JADX WARN: Type inference failed for: r3v61 */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v8, types: [in.swiggy.android.apputils.interfaces.a] */
    /* JADX WARN: Type inference failed for: r3v86 */
    /* JADX WARN: Type inference failed for: r3v87, types: [androidx.databinding.ObservableBoolean, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r44v17 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10, types: [androidx.databinding.z] */
    /* JADX WARN: Type inference failed for: r4v2, types: [in.swiggy.android.feature.search.facets.f] */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v6, types: [in.swiggy.android.listingkit.interfaces.l] */
    /* JADX WARN: Type inference failed for: r52v10 */
    /* JADX WARN: Type inference failed for: r52v11 */
    /* JADX WARN: Type inference failed for: r52v4 */
    /* JADX WARN: Type inference failed for: r52v5 */
    /* JADX WARN: Type inference failed for: r52v6 */
    /* JADX WARN: Type inference failed for: r52v8 */
    /* JADX WARN: Type inference failed for: r52v9 */
    /* JADX WARN: Type inference failed for: r59v10 */
    /* JADX WARN: Type inference failed for: r59v11 */
    /* JADX WARN: Type inference failed for: r59v12 */
    /* JADX WARN: Type inference failed for: r59v13 */
    /* JADX WARN: Type inference failed for: r59v14 */
    /* JADX WARN: Type inference failed for: r59v15 */
    /* JADX WARN: Type inference failed for: r59v16 */
    /* JADX WARN: Type inference failed for: r59v9 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [kotlin.jvm.functions.Function0] */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r70v1 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32, types: [androidx.databinding.ObservableInt, androidx.databinding.n] */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r8v14, types: [in.swiggy.android.commonapp.databinding.x0] */
    /* JADX WARN: Type inference failed for: r99v0, types: [androidx.databinding.z, in.swiggy.android.databinding.i0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:477:0x0726
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 4019
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.databinding.i0.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            if (this.p1 == 0 && this.x1 == 0) {
                return this.Q.p() || this.R.p() || this.Y.p() || this.S.p() || this.Z.p() || this.I.p() || this.p0.p() || this.B.p();
            }
            return true;
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.p1 = FileUtils.ONE_PB;
            this.x1 = 0L;
        }
        this.Q.t();
        this.R.t();
        this.Y.t();
        this.S.t();
        this.Z.t();
        this.I.t();
        this.p0.t();
        this.B.t();
        C();
    }
}
