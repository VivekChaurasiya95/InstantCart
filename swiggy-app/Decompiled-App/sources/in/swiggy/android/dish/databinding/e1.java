package in.swiggy.android.dish.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.ObservableBoolean;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class e1 extends androidx.databinding.z {
    public static final SparseIntArray B;
    public long A;
    public final DlsTextView w;
    public final DlsTextView x;
    public final SwiggyCommonRecyclerView y;
    public in.swiggy.android.dish.customisation.viewmodels.h0 z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.group_item_container, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, null, B);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[1];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        this.w = dlsTextView;
        this.x = dlsTextView2;
        this.y = swiggyCommonRecyclerView;
        this.A = -1L;
        linearLayout.setTag(null);
        dlsTextView.setTag(null);
        dlsTextView2.setTag(null);
        swiggyCommonRecyclerView.setTag(null);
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 == 0) {
                synchronized (this) {
                    this.A |= 2;
                }
                return true;
            }
            if (i3 != 122) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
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
            this.A |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.dish.customisation.viewmodels.h0 h0Var = (in.swiggy.android.dish.customisation.viewmodels.h0) obj;
        R(1, h0Var);
        this.z = h0Var;
        synchronized (this) {
            this.A |= 2;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        androidx.databinding.q qVar;
        String str;
        in.swiggy.android.dish.customisation.viewmodels.b bVar;
        String str2;
        float dimension;
        float f2;
        float dimension2;
        String str3;
        in.swiggy.android.dish.customisation.viewmodels.b bVar2;
        String strD;
        float dimension3;
        Boolean bool;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.h0 h0Var = this.z;
        if ((63 & j2) != 0) {
            long j6 = j2 & 34;
            j4 = 42;
            if (j6 != 0) {
                if (h0Var != null) {
                    str3 = h0Var.n.mName;
                    bVar2 = new in.swiggy.android.dish.customisation.viewmodels.b(h0Var, 1);
                    j5 = 38;
                    bool = h0Var.f43445k;
                } else {
                    j5 = 38;
                    str3 = null;
                    bVar2 = null;
                    bool = null;
                }
                boolean zG = androidx.databinding.z.G(bool);
                if (j6 != 0) {
                    j2 |= zG ? 128L : 64L;
                }
                dimension = this.y.getResources().getDimension(zG ? in.swiggy.android.commonsui.ui.g.dimen_28dp : in.swiggy.android.dls.h.spacing_xx_small);
            } else {
                j5 = 38;
                str3 = null;
                bVar2 = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            long j7 = j2 & 35;
            if (j7 != 0) {
                ObservableBoolean observableBoolean = h0Var != null ? h0Var.r : null;
                R(0, observableBoolean);
                boolean z2 = observableBoolean != null ? observableBoolean.b : false;
                if (j7 != 0) {
                    j2 |= z2 ? 512L : 256L;
                }
                dimension2 = this.y.getResources().getDimension(z2 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_7dp);
            } else {
                dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 50) != 0) {
                if (h0Var != null) {
                    strD = "";
                    j3 = 50;
                    if (h0Var.f43446l > 1) {
                        strD = h0Var.f43447m.d(in.swiggy.android.dish.j.select_any, 1);
                    }
                } else {
                    j3 = 50;
                    strD = null;
                }
                z = !(strD != null ? strD.isEmpty() : false);
            } else {
                j3 = 50;
                z = false;
                strD = null;
            }
            long j8 = j2 & j5;
            if (j8 != 0) {
                ObservableBoolean observableBoolean2 = h0Var != null ? h0Var.q : null;
                R(2, observableBoolean2);
                boolean z3 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j8 != 0) {
                    j2 |= z3 ? 2048L : FileUtils.ONE_KB;
                }
                dimension3 = this.y.getResources().getDimension(z3 ? in.swiggy.android.commonsui.ui.g.dimen_2dp : in.swiggy.android.commonsui.ui.g.dimen_7dp);
            } else {
                dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & 42) != 0) {
                qVar = h0Var != null ? h0Var.o : null;
                T(3, qVar);
            } else {
                qVar = null;
            }
            str2 = strD;
            bVar = bVar2;
            str = str3;
            f2 = dimension3;
        } else {
            j3 = 50;
            j4 = 42;
            j5 = 38;
            z = false;
            qVar = null;
            str = null;
            bVar = null;
            str2 = null;
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            dimension2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j9 = 32 & j2;
        HashMap map = j9 != 0 ? (HashMap) in.swiggy.android.dish.viewprovider.a.f43849a.getF87262a() : null;
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.bumptech.glide.d.y0(this.w, str2);
        }
        if ((j2 & 34) != 0) {
            com.bumptech.glide.d.y0(this.x, str);
            kotlin.jvm.internal.m.e0(this.y, dimension);
            in.swiggy.android.mvvm.bindingadapters.b.x0(this.y, bVar);
        }
        if ((j2 & j5) != 0) {
            in.swiggy.android.network.interceptors.v.F(this.y, f2);
        }
        if ((j2 & 35) != 0) {
            in.swiggy.android.network.interceptors.v.A(this.y, dimension2);
        }
        if (j9 != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.y, false);
            com.facebook.appevents.c.n0(this.y, true);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 32L;
        }
        C();
    }
}
