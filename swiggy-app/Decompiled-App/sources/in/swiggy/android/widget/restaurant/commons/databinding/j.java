package in.swiggy.android.widget.restaurant.commons.databinding;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.dls.haptics.Haptic;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.network.interceptors.v;
import kotlin.jvm.functions.Function0;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends z {
    public static final androidx.work.impl.model.z I;
    public final AppCompatImageView A;
    public final DlsTextView B;
    public final c C;
    public final g D;
    public final r E;
    public final DlsTextView F;
    public in.swiggy.android.widget.restaurant.commons.k G;
    public long H;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final AppCompatImageView y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(10);
        I = zVar;
        zVar.Q(0, new String[]{"search_restaurant_rating_v4", "layout_dish_search_v4_swiggy_one_optimised", "layout_dish_search_v4_offers_optimised"}, new int[]{7, 8, 9}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_restaurant_rating_v4, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_swiggy_one_optimised, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_offers_optimised});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 10, I, null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[2];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[4];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        c cVar = (c) objArrX[9];
        g gVar2 = (g) objArrX[8];
        r rVar = (r) objArrX[7];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = appCompatImageView3;
        this.z = constraintLayout;
        this.A = appCompatImageView4;
        this.B = dlsTextView;
        this.C = cVar;
        this.D = gVar2;
        this.E = rVar;
        this.F = dlsTextView2;
        this.H = -1L;
        appCompatImageView.setTag(null);
        appCompatImageView2.setTag(null);
        appCompatImageView3.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView4.setTag(null);
        dlsTextView.setTag(null);
        if (cVar != null) {
            cVar.f10148k = this;
        }
        if (gVar2 != null) {
            gVar2.f10148k = this;
        }
        if (rVar != null) {
            rVar.f10148k = this;
        }
        dlsTextView2.setTag(null);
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
                this.H |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.E.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.C.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.widget.restaurant.commons.k) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.restaurant.commons.k kVar) {
        this.G = kVar;
        synchronized (this) {
            this.H |= 64;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:72:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0117  */
    /* JADX WARN: Code duplicated, block: B:77:0x0130  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        float f2;
        String str;
        String str2;
        boolean z;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        boolean z2;
        String str3;
        Function0 function0;
        TextColor textColor;
        String str4;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        Function0 function1;
        TextColor textColor2;
        String str5;
        in.swiggy.android.widget.restaurant.commons.m mVar2;
        boolean z12;
        boolean z13;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar2;
        long j6;
        boolean z14;
        boolean z15;
        ObservableField observableField;
        Function0 function2;
        String str6;
        TextColor textColor3;
        String str7;
        in.swiggy.android.widget.restaurant.commons.m mVar3;
        String str8;
        String str9;
        boolean z16;
        boolean z17;
        boolean z18;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar3;
        synchronized (this) {
            j2 = this.H;
            this.H = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.G;
        long j7 = 193;
        long j8 = 192;
        if ((233 & j2) != 0) {
            if ((j2 & 193) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = kVar != null ? kVar.x : null;
                R(0, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            long j9 = j2 & 192;
            if (j9 != 0) {
                if (kVar != null) {
                    str6 = kVar.d0;
                    function2 = kVar.b;
                    j3 = 224;
                    textColor3 = kVar.e0;
                    str7 = kVar.f77218m;
                    j4 = 200;
                    mVar3 = kVar.u;
                    str8 = kVar.t;
                    str9 = kVar.o;
                    z16 = kVar.U;
                    z17 = kVar.f0;
                    z18 = kVar.W;
                    bVar3 = kVar.T;
                } else {
                    j3 = 224;
                    j4 = 200;
                    function2 = null;
                    str6 = null;
                    textColor3 = null;
                    str7 = null;
                    mVar3 = null;
                    str8 = null;
                    str9 = null;
                    z16 = false;
                    z17 = false;
                    z18 = false;
                    bVar3 = null;
                }
                if (j9 != 0) {
                    j2 |= z17 ? 2048L : FileUtils.ONE_KB;
                }
                long j10 = j2;
                float dimension = this.z.getResources().getDimension(z17 ? in.swiggy.android.dls.h.spacing_small : in.swiggy.android.dls.h.spacing_medium);
                boolean z19 = mVar3 != null ? mVar3.f77228j : false;
                if ((j10 & j8) != 0) {
                    j10 |= z19 ? 512L : 256L;
                }
                boolean z20 = (str9 != null ? str9.length() : 0) > 0;
                if ((j10 & j8) != 0) {
                    j10 |= z20 ? 8192L : 4096L;
                }
                z13 = z18;
                z4 = z16;
                str = str8;
                str5 = str7;
                str3 = str6;
                function1 = function2;
                z11 = z19;
                TextColor textColor4 = textColor3;
                f2 = dimension;
                j2 = j10;
                bVar2 = bVar3;
                z5 = z17;
                z12 = z20;
                mVar2 = mVar3;
                textColor2 = textColor4;
            } else {
                j7 = 193;
                j8 = 192;
                j3 = 224;
                j4 = 200;
                f2 = 0.0f;
                z11 = false;
                function1 = null;
                str3 = null;
                textColor2 = null;
                str5 = null;
                mVar2 = null;
                str = null;
                z12 = false;
                z4 = false;
                z5 = false;
                z13 = false;
                bVar2 = null;
            }
            if ((j2 & j4) != 0) {
                j6 = j2;
                ObservableBoolean observableBoolean2 = kVar != null ? kVar.n0 : null;
                R(3, observableBoolean2);
                z14 = observableBoolean2 != null ? observableBoolean2.b : false;
                if ((j6 & j3) != 0) {
                    if (kVar != null) {
                        observableField = kVar.m0;
                    } else {
                        observableField = null;
                    }
                    z15 = z14;
                    R(5, observableField);
                    str2 = observableField != null ? (String) observableField.e() : null;
                    mVar = mVar2;
                    str4 = str5;
                    textColor = textColor2;
                    function0 = function1;
                    bVar = bVar2;
                    j5 = j6;
                    z7 = z12;
                    z3 = z13;
                    z6 = z11;
                    z = z15;
                } else {
                    z15 = z14;
                }
                mVar = mVar2;
                str4 = str5;
                textColor = textColor2;
                function0 = function1;
                bVar = bVar2;
                j5 = j6;
                z7 = z12;
                z3 = z13;
                z6 = z11;
                z = z15;
            } else {
                j6 = j2;
            }
            if ((j6 & j3) != 0) {
                if (kVar != null) {
                    observableField = kVar.m0;
                } else {
                    observableField = null;
                }
                z15 = z14;
                R(5, observableField);
                if (observableField != null) {
                }
                mVar = mVar2;
                str4 = str5;
                textColor = textColor2;
                function0 = function1;
                bVar = bVar2;
                j5 = j6;
                z7 = z12;
                z3 = z13;
                z6 = z11;
                z = z15;
            } else {
                z15 = z14;
            }
            mVar = mVar2;
            str4 = str5;
            textColor = textColor2;
            function0 = function1;
            bVar = bVar2;
            j5 = j6;
            z7 = z12;
            z3 = z13;
            z6 = z11;
            z = z15;
        } else {
            j7 = 193;
            j8 = 192;
            j3 = 224;
            j4 = 200;
            j5 = j2;
            f2 = 0.0f;
            str = null;
            str2 = null;
            z = false;
            bVar = null;
            z2 = false;
            str3 = null;
            function0 = null;
            textColor = null;
            str4 = null;
            mVar = null;
            z3 = false;
            z4 = false;
            z5 = false;
            z6 = false;
            z7 = false;
        }
        boolean z21 = (j5 & 8704) != 0 ? !z5 : false;
        long j11 = j5 & j8;
        if (j11 != 0) {
            boolean z22 = z6 ? z21 : false;
            if (!z7) {
                z21 = false;
            }
            z9 = z22;
            z8 = z21;
        } else {
            z8 = false;
            z9 = false;
        }
        if (j11 != 0) {
            z10 = z2;
            com.facebook.appevents.c.z0(this.w, z4);
            com.facebook.appevents.c.z0(this.x, z3);
            com.google.android.play.core.splitinstall.l.K(this.y, str, BucketKey$BucketKeyValue.PASSIVE);
            v.A(this.z, f2);
            androidx.transition.h.S(this.z, Haptic.Weak, function0);
            com.bumptech.glide.d.y0(this.B, str3);
            com.facebook.appevents.c.z0(this.B, z5);
            this.B.setTextColor(textColor);
            com.facebook.appevents.c.z0(this.C.f10142e, z8);
            this.C.Z(kVar);
            com.facebook.appevents.c.z0(this.D.f10142e, z9);
            this.D.Z(mVar);
            this.E.Z(bVar);
            in.swiggy.android.notificationkit.processors.b.j(this.F, str4);
            if (z.p >= 4) {
                this.F.setContentDescription(str4);
            }
        } else {
            z10 = z2;
        }
        if ((j5 & j7) != 0) {
            com.facebook.appevents.c.z0(this.y, z10);
        }
        if ((j5 & j4) != 0) {
            com.facebook.appevents.c.z0(this.A, z);
        }
        if ((j5 & j3) != 0) {
            com.google.android.play.core.splitinstall.l.K(this.A, str2, BucketKey$BucketKeyValue.PASSIVE);
        }
        this.E.h();
        this.D.h();
        this.C.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.E.p() || this.D.p() || this.C.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 128L;
        }
        this.E.t();
        this.D.t();
        this.C.t();
        C();
    }
}
