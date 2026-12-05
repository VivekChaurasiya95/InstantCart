package in.swiggy.android.commonapp.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.ObservableField;
import com.google.android.exoplayer2.ui.StyledPlayerView;

/* JADX INFO: loaded from: classes4.dex */
public final class u4 extends androidx.databinding.z {
    public static final SparseIntArray H;
    public final StyledPlayerView A;
    public final FrameLayout B;
    public final ProgressBar C;
    public in.swiggy.android.mvvm.viewmodels.dynamicWidget.a D;
    public u1 E;
    public u1 F;
    public long G;
    public final FrameLayout w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.commonapp.h.widget_video, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u4(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 7, null, H);
        FrameLayout frameLayout = (FrameLayout) objArrX[4];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[2];
        FrameLayout frameLayout2 = (FrameLayout) objArrX[5];
        StyledPlayerView styledPlayerView = (StyledPlayerView) objArrX[6];
        FrameLayout frameLayout3 = (FrameLayout) objArrX[0];
        ProgressBar progressBar = (ProgressBar) objArrX[1];
        this.w = frameLayout;
        this.x = appCompatImageView;
        this.y = appCompatImageView2;
        this.z = frameLayout2;
        this.A = styledPlayerView;
        this.B = frameLayout3;
        this.C = progressBar;
        this.G = -1L;
        frameLayout.setTag(null);
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        frameLayout2.setTag(null);
        frameLayout3.setTag(null);
        progressBar.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 == 0) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 4;
            }
            return true;
        }
        if (i2 != 3) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.D = (in.swiggy.android.mvvm.viewmodels.dynamicWidget.a) obj;
        synchronized (this) {
            this.G |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int iF;
        u1 u1Var;
        String str;
        u1 u1Var2;
        int iF2;
        String str2;
        String str3;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.dynamicWidget.a aVar = this.D;
        long j4 = 52;
        if ((63 & j2) != 0) {
            if ((j2 & 49) == 0) {
                str = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f58104m : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & 50) == 0) {
                str3 = null;
            } else {
                ObservableField observableField2 = aVar != null ? aVar.f58103l : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                } else {
                    str3 = null;
                }
            }
            if ((j2 & 48) == 0 || aVar == null) {
                j3 = 56;
                u1Var = null;
                u1Var2 = null;
            } else {
                u1Var = this.E;
                if (u1Var == null) {
                    j3 = 56;
                    u1Var = new u1(7);
                    this.E = u1Var;
                } else {
                    j3 = 56;
                }
                u1Var.b = aVar;
                u1Var2 = this.F;
                if (u1Var2 == null) {
                    u1Var2 = new u1(6);
                    this.F = u1Var2;
                }
                u1Var2.b = aVar;
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField3 = aVar != null ? aVar.f58101j : null;
                R(2, observableField3);
                iF2 = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF2 = 0;
            }
            if ((j2 & j3) != 0) {
                ObservableField observableField4 = aVar != null ? aVar.f58102k : null;
                R(3, observableField4);
                str2 = str3;
                iF = androidx.databinding.z.F(observableField4 != null ? (Integer) observableField4.e() : null);
            } else {
                str2 = str3;
                iF = 0;
            }
        } else {
            j4 = 52;
            j3 = 56;
            iF = 0;
            u1Var = null;
            str = null;
            u1Var2 = null;
            iF2 = 0;
            str2 = null;
        }
        if ((j2 & 48) != 0) {
            com.facebook.appevents.c.o0(this.w, u1Var);
            com.facebook.appevents.c.o0(this.z, u1Var);
            com.facebook.appevents.c.o0(this.B, u1Var2);
        }
        if ((j2 & 49) != 0 && androidx.databinding.z.p >= 4) {
            this.x.setContentDescription(str);
            this.y.setContentDescription(str);
        }
        if ((j2 & 50) != 0) {
            AppCompatImageView appCompatImageView = this.x;
            com.facebook.appevents.c.W(appCompatImageView, str2, appCompatImageView.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
            AppCompatImageView appCompatImageView2 = this.y;
            com.facebook.appevents.c.W(appCompatImageView2, str2, appCompatImageView2.getResources().getString(in.swiggy.android.track.n.accessibility_role_button), null, null, null);
        }
        if ((32 & j2) != 0) {
            FrameLayout frameLayout = this.B;
            com.facebook.appevents.c.W(frameLayout, null, frameLayout.getResources().getString(in.swiggy.android.track.n.view), null, null, null);
        }
        if ((j2 & j3) != 0) {
            this.C.setMax(iF);
        }
        if ((j2 & j4) != 0) {
            this.C.setProgress(iF2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.G != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.G = 32L;
        }
        C();
    }
}
