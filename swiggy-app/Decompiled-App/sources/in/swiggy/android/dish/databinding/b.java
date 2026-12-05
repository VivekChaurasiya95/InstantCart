package in.swiggy.android.dish.databinding;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dash.databinding.h1;
import in.swiggy.android.dls.textview.DlsTextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends androidx.databinding.z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public final View A;
    public in.swiggy.android.dish.customisation.viewmodels.g B;
    public h1 C;
    public long D;
    public final AppCompatImageView w;
    public final a x;
    public final RecyclerView y;
    public final DlsTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        E = zVar;
        zVar.Q(0, new String[]{"combo_crouton_layout"}, new int[]{5}, new int[]{in.swiggy.android.dish.h.combo_crouton_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.title_layout, 6);
        sparseIntArray.put(in.swiggy.android.dish.g.combos_list_layout, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 8, E, F);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        a aVar = (a) objArrX[5];
        RecyclerView recyclerView = (RecyclerView) objArrX[4];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view2 = (View) objArrX[1];
        this.w = appCompatImageView;
        this.x = aVar;
        this.y = recyclerView;
        this.z = dlsTextView;
        this.A = view2;
        this.D = -1L;
        appCompatImageView.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        recyclerView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        dlsTextView.setTag(null);
        view2.setTag(null);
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
                this.D |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 4;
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
            this.D |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dish.customisation.viewmodels.g) obj;
        synchronized (this) {
            this.D |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f7  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float dimension;
        float dimension2;
        in.swiggy.android.dish.crouton.b bVar;
        int i2;
        h1 h1Var;
        Drawable drawableQ;
        String str;
        androidx.databinding.q qVar;
        in.swiggy.android.dish.crouton.b bVarS3;
        boolean z;
        h1 h1Var2;
        Resources resources;
        int i3;
        Resources resources2;
        int i4;
        Resources resources3;
        int i5;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.g gVar = this.B;
        long j5 = 59 & j2;
        float dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            long j6 = j2 & 48;
            if (j6 != 0) {
                if (gVar != null) {
                    h1Var2 = this.C;
                    if (h1Var2 == null) {
                        h1Var2 = new h1(14);
                        this.C = h1Var2;
                    }
                    h1Var2.b = gVar;
                    z = gVar.n;
                    bVarS3 = gVar.S3();
                } else {
                    z = false;
                    h1Var2 = null;
                    bVarS3 = null;
                }
                if (j6 != 0) {
                    j2 |= z ? 10880L : 5440L;
                }
                RecyclerView recyclerView = this.y;
                if (z) {
                    resources = recyclerView.getResources();
                    j3 = 56;
                    i3 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    j3 = 56;
                    resources = recyclerView.getResources();
                    i3 = in.swiggy.android.dls.h.spacing_medium;
                }
                dimension = resources.getDimension(i3);
                drawableQ = com.bumptech.glide.e.q(this.y.getContext(), z ? in.swiggy.android.customisationsheets.c.rv_white_border_16dp : in.swiggy.android.dish.f.solid_color_secondary_bg);
                RecyclerView recyclerView2 = this.y;
                if (z) {
                    resources2 = recyclerView2.getResources();
                    j4 = 50;
                    i4 = in.swiggy.android.dls.h.spacing_medium;
                } else {
                    j4 = 50;
                    resources2 = recyclerView2.getResources();
                    i4 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                dimension2 = resources2.getDimension(i4);
                RecyclerView recyclerView3 = this.y;
                if (z) {
                    resources3 = recyclerView3.getResources();
                    i5 = in.swiggy.android.dls.h.spacing_large;
                } else {
                    resources3 = recyclerView3.getResources();
                    i5 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                }
                h1 h1Var3 = h1Var2;
                dimension3 = resources3.getDimension(i5);
                h1Var = h1Var3;
            } else {
                j3 = 56;
                j4 = 50;
                dimension = 0.0f;
                dimension2 = 0.0f;
                h1Var = null;
                drawableQ = null;
                bVarS3 = null;
            }
            if ((j2 & 49) == 0) {
                str = null;
            } else {
                ObservableField observableField = gVar != null ? gVar.p : null;
                R(0, observableField);
                if (observableField != null) {
                    str = (String) observableField.e();
                } else {
                    str = null;
                }
            }
            if ((j2 & j4) != 0) {
                qVar = gVar != null ? gVar.q : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j3) == 0) {
                bVar = bVarS3;
                i2 = 0;
            } else {
                ObservableInt observableInt = gVar != null ? gVar.o : null;
                R(3, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                    bVar = bVarS3;
                } else {
                    bVar = bVarS3;
                    i2 = 0;
                }
            }
        } else {
            j3 = 56;
            j4 = 50;
            dimension = 0.0f;
            dimension2 = 0.0f;
            bVar = null;
            i2 = 0;
            h1Var = null;
            drawableQ = null;
            str = null;
            qVar = null;
        }
        long j7 = j2 & 32;
        HashMap map = j7 != 0 ? (HashMap) in.swiggy.android.dish.viewprovider.a.f43854g.getF87262a() : null;
        if ((48 & j2) != 0) {
            com.facebook.appevents.c.o0(this.w, h1Var);
            this.x.Z(bVar);
            kotlin.jvm.internal.m.e0(this.y, dimension3);
            this.y.setBackground(drawableQ);
            in.swiggy.android.network.interceptors.v.E(this.y, dimension);
            in.swiggy.android.network.interceptors.v.B(this.y, dimension);
            kotlin.jvm.internal.m.i0(this.y, dimension2);
            kotlin.jvm.internal.m.f0(this.y, dimension2);
            com.facebook.appevents.c.o0(this.A, h1Var);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if (j7 != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        if ((j2 & 49) != 0) {
            com.bumptech.glide.d.y0(this.z, str);
        }
        if ((j2 & j3) != 0) {
            kotlin.jvm.internal.m.d0(this.A, i2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 32L;
        }
        this.x.t();
        C();
    }
}
