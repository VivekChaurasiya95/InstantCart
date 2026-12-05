package in.swiggy.android.dogallery.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.view.SwiggyToolbar;
import kotlin.jvm.internal.m;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends z {
    public static final SparseIntArray J;
    public final ConstraintLayout A;
    public final ProgressBar B;
    public final AppCompatEditText C;
    public final LinearLayout D;
    public final DlsTextView E;
    public final SwiggyToolbar F;
    public final ViewPager2 G;
    public in.swiggy.android.dogallery.viewmodel.d H;
    public long I;
    public final AppCompatImageView w;
    public final AppCompatImageView x;
    public final DlsTextView y;
    public final RecyclerView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dogallery.e.search_icon_left_iv, 5);
        sparseIntArray.put(in.swiggy.android.dogallery.e.search_bar, 6);
        sparseIntArray.put(in.swiggy.android.dogallery.e.search_status, 7);
        sparseIntArray.put(in.swiggy.android.dogallery.e.arrow_previous, 8);
        sparseIntArray.put(in.swiggy.android.dogallery.e.arrow_next, 9);
        sparseIntArray.put(in.swiggy.android.dogallery.e.view_pager, 10);
        sparseIntArray.put(in.swiggy.android.dogallery.e.menu_counter, 11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 12, null, J);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[9];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrX[8];
        DlsTextView dlsTextView = (DlsTextView) objArrX[11];
        RecyclerView recyclerView = (RecyclerView) objArrX[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        ProgressBar progressBar = (ProgressBar) objArrX[4];
        AppCompatEditText appCompatEditText = (AppCompatEditText) objArrX[6];
        LinearLayout linearLayout = (LinearLayout) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[7];
        SwiggyToolbar swiggyToolbar = (SwiggyToolbar) objArrX[1];
        ViewPager2 viewPager2 = (ViewPager2) objArrX[10];
        this.w = appCompatImageView;
        this.x = appCompatImageView2;
        this.y = dlsTextView;
        this.z = recyclerView;
        this.A = constraintLayout;
        this.B = progressBar;
        this.C = appCompatEditText;
        this.D = linearLayout;
        this.E = dlsTextView2;
        this.F = swiggyToolbar;
        this.G = viewPager2;
        this.I = -1L;
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
        progressBar.setTag(null);
        linearLayout.setTag(null);
        swiggyToolbar.setTag(null);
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
                this.I |= 1;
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
            this.I |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.H = (in.swiggy.android.dogallery.viewmodel.d) obj;
        synchronized (this) {
            this.I |= 4;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0034  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        int i2;
        int i3;
        Boolean bool;
        String str;
        int iR3;
        in.swiggy.dls.common_component_kit.util.a aVar;
        boolean z;
        synchronized (this) {
            j2 = this.I;
            this.I = 0L;
        }
        in.swiggy.android.dogallery.viewmodel.d dVar = this.H;
        in.swiggy.dls.common_component_kit.util.a aVar2 = null;
        bool = null;
        Boolean bool2 = null;
        if ((15 & j2) != 0) {
            if ((j2 & 13) == 0) {
                str = null;
            } else {
                ObservableField observableField = dVar != null ? dVar.w : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            long j4 = j2 & 12;
            j3 = 0;
            if (j4 != 0) {
                if (dVar != null) {
                    aVar = dVar.x;
                    z = dVar.f47164l;
                    iR3 = dVar.R3();
                } else {
                    z = false;
                    iR3 = 0;
                    aVar = null;
                }
                if (j4 != 0) {
                    j2 |= z ? 32L : 16L;
                }
                i3 = z ? 0 : 8;
            } else {
                i3 = 0;
                iR3 = 0;
                aVar = null;
            }
            if ((j2 & 14) != 0) {
                ObservableField observableField2 = dVar != null ? dVar.s : null;
                R(1, observableField2);
                if (observableField2 != null) {
                    bool2 = (Boolean) observableField2.e();
                }
            }
            bool = bool2;
            aVar2 = aVar;
            i2 = iR3;
        } else {
            j3 = 0;
            i2 = 0;
            i3 = 0;
            bool = null;
            str = null;
        }
        if ((12 & j2) != j3) {
            _COROUTINE.a.E(this.z, aVar2);
            ConstraintLayout constraintLayout = this.A;
            if (constraintLayout != null) {
                constraintLayout.setBackgroundColor(i2);
            }
            m.d(this.D, i3);
        }
        if ((8 & j2) != j3) {
            u.h(this.A, true, true, false);
        }
        if ((j2 & 14) != j3) {
            m.e(this.B, bool);
        }
        if ((j2 & 13) != j3) {
            this.F.setTitle(str);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.I != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.I = 8L;
        }
        C();
    }
}
