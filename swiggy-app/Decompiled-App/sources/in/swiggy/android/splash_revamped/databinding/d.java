package in.swiggy.android.splash_revamped.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.g;
import androidx.databinding.z;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.splashrevamped.view.CorneredIconView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends z {
    public static final SparseIntArray L;
    public final MotionLayout A;
    public final ImageView B;
    public final View C;
    public final CorneredIconView D;
    public final DLSLottieAnimationView E;
    public final View F;
    public final AppCompatImageView G;
    public final View H;
    public in.swiggy.android.splashrevamped.viewmodel.a I;
    public c J;
    public long K;
    public final DlsTextView w;
    public final FrameLayout x;
    public final DlsTextView y;
    public final View z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.top_spacer, 4);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.top_spacer_child_view, 5);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.address_bar_fake, 6);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.swiggy_splash_view, 7);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.dynamic_image, 8);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.lottie_sample, 9);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.gradient_view, 10);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.icon_view, 11);
        sparseIntArray.put(in.swiggy.android.splash_revamped.c.spacer, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 13, null, L);
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        FrameLayout frameLayout = (FrameLayout) objArrX[6];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        View view2 = (View) objArrX[1];
        MotionLayout motionLayout = (MotionLayout) objArrX[0];
        ImageView imageView = (ImageView) objArrX[8];
        View view3 = (View) objArrX[10];
        CorneredIconView corneredIconView = (CorneredIconView) objArrX[11];
        DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX[9];
        View view4 = (View) objArrX[12];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[7];
        View view5 = (View) objArrX[5];
        this.w = dlsTextView;
        this.x = frameLayout;
        this.y = dlsTextView2;
        this.z = view2;
        this.A = motionLayout;
        this.B = imageView;
        this.C = view3;
        this.D = corneredIconView;
        this.E = dLSLottieAnimationView;
        this.F = view4;
        this.G = appCompatImageView;
        this.H = view5;
        this.K = -1L;
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        view2.setTag(null);
        motionLayout.setTag(null);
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
                this.K |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.I = (in.swiggy.android.splashrevamped.viewmodel.a) obj;
        synchronized (this) {
            this.K |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0033  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        String str;
        c cVar;
        String str2;
        synchronized (this) {
            j2 = this.K;
            j3 = 0;
            this.K = 0L;
        }
        in.swiggy.android.splashrevamped.viewmodel.a aVar = this.I;
        int i2 = 0;
        String str3 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str2 = null;
            } else {
                ObservableField observableField = aVar != null ? aVar.f64597h : null;
                R(0, observableField);
                if (observableField != null) {
                    str2 = (String) observableField.e();
                } else {
                    str2 = null;
                }
            }
            if ((j2 & 12) == 0 || aVar == null) {
                cVar = null;
            } else {
                int i3 = aVar.X;
                cVar = this.J;
                if (cVar == null) {
                    cVar = new c(i2);
                    this.J = cVar;
                }
                cVar.b = aVar;
                i2 = i3;
            }
            if ((j2 & 14) != j3) {
                ObservableField observableField2 = aVar != null ? aVar.f64598i : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    str3 = (String) observableField2.e();
                }
            }
            str = str3;
            str3 = str2;
        } else {
            j3 = 0;
            str = null;
            cVar = null;
        }
        if ((j2 & 13) != j3) {
            com.bumptech.glide.d.y0(this.w, str3);
        }
        if ((j2 & 14) != j3) {
            com.bumptech.glide.d.y0(this.y, str);
        }
        if ((j2 & 12) != j3) {
            com.facebook.appevents.c.o0(this.z, cVar);
            m.X(this.A, i2);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.K = 8L;
        }
        C();
    }
}
