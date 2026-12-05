package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.google.mlkit.genai.common.GenAiException;
import in.swiggy.android.dls.DLSLottieAnimationView;
import org.apache.commons.io.FileUtils;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final class a5 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z P;
    public static final SparseIntArray Q;
    public final androidx.compose.runtime.internal.b A;
    public final androidx.compose.runtime.internal.b B;
    public final androidx.compose.runtime.internal.b C;
    public final View D;
    public final androidx.compose.runtime.internal.b E;
    public final ImageView F;
    public final View G;
    public final DLSLottieAnimationView H;
    public final View I;
    public in.swiggy.android.mvvm.home.viewmodel.w J;
    public final ConstraintLayout K;
    public final v L;
    public final View M;
    public final View N;
    public long O;
    public final FrameLayout w;
    public final LinearLayout x;
    public final androidx.compose.runtime.internal.b y;
    public final androidx.compose.runtime.internal.b z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(17);
        P = zVar;
        zVar.Q(1, new String[]{"category_tab_view"}, new int[]{16}, new int[]{in.swiggy.android.commonapp.i.category_tab_view});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.food_address_bar, 3);
        sparseIntArray.put(in.swiggy.android.commonapp.h.im_address_bar, 4);
        sparseIntArray.put(in.swiggy.android.commonapp.h.dineout_address_bar, 5);
        sparseIntArray.put(in.swiggy.android.commonapp.h.scenes_address_bar, 6);
        sparseIntArray.put(in.swiggy.android.commonapp.h.gifting_address_bar, 7);
        sparseIntArray.put(in.swiggy.android.commonapp.h.global_pmm_header_stub, 15);
    }

    public a5(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 17, P, Q);
        FrameLayout frameLayout = (FrameLayout) objArrX[2];
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[5]);
        androidx.compose.runtime.internal.b bVar2 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        androidx.compose.runtime.internal.b bVar3 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[7]);
        androidx.compose.runtime.internal.b bVar4 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[15]);
        androidx.compose.runtime.internal.b bVar5 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[4]);
        View view2 = (View) objArrX[8];
        androidx.compose.runtime.internal.b bVar6 = new androidx.compose.runtime.internal.b((ViewStub) objArrX[6]);
        ImageView imageView = (ImageView) objArrX[10];
        View view3 = (View) objArrX[9];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[12];
        View view4 = (View) objArrX[11];
        super(30, view, gVar);
        this.w = frameLayout;
        this.x = linearLayout;
        this.y = bVar;
        this.z = bVar2;
        this.A = bVar3;
        this.B = bVar4;
        this.C = bVar5;
        this.D = view2;
        this.E = bVar6;
        this.F = imageView;
        this.G = view3;
        this.H = dLSLottieAnimationView;
        this.I = view4;
        this.O = -1L;
        frameLayout.setTag(null);
        linearLayout.setTag(null);
        bVar.f6555e = this;
        bVar2.f6555e = this;
        bVar3.f6555e = this;
        bVar4.f6555e = this;
        bVar5.f6555e = this;
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        v vVar = (v) objArrX[16];
        this.L = vVar;
        if (vVar != null) {
            vVar.f10148k = this;
        }
        View view5 = (View) objArrX[13];
        this.M = view5;
        view5.setTag(null);
        View view6 = (View) objArrX[14];
        this.N = view6;
        view6.setTag(null);
        view2.setTag(null);
        bVar6.f6555e = this;
        imageView.setTag(null);
        view3.setTag(null);
        dLSLottieAnimationView.setTag(null);
        view4.setTag(null);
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
            case 26:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 67108864;
                    break;
                }
                return true;
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 134217728;
                    break;
                }
                return true;
            case 28:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 268435456;
                    break;
                }
                return true;
            case 29:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.O |= 536870912;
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
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.home.viewmodel.w wVar = (in.swiggy.android.mvvm.home.viewmodel.w) obj;
        R(1, wVar);
        this.J = wVar;
        synchronized (this) {
            this.O |= 2;
        }
        c(225);
        C();
        return true;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because the return value of "jadx.core.dex.instructions.PhiInsn.getResult()" is null
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:117)
        	at jadx.core.dex.visitors.InitCodeVariables.lambda$collectConnectedVars$1(InitCodeVariables.java:124)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:121)
        	at jadx.core.dex.visitors.InitCodeVariables.collectConnectedVars(InitCodeVariables.java:119)
        	at jadx.core.dex.visitors.InitCodeVariables.setCodeVar(InitCodeVariables.java:82)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVar(InitCodeVariables.java:74)
        	at jadx.core.dex.visitors.InitCodeVariables.initCodeVars(InitCodeVariables.java:48)
        	at jadx.core.dex.visitors.InitCodeVariables.visit(InitCodeVariables.java:29)
        */
    @Override // androidx.databinding.z
    public final void g() {
        /*
            Method dump skipped, instruction units count: 2932
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: in.swiggy.android.commonapp.databinding.a5.g():void");
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.O != 0) {
                    return true;
                }
                return this.L.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.O = FileUtils.ONE_GB;
        }
        this.L.t();
        C();
    }
}
