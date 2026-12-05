package in.swiggy.android.instamart_widgets.databinding;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends z {
    public static final SparseIntArray D;
    public final View A;
    public final View B;
    public long C;
    public final View w;
    public final DlsTextView x;
    public final SwiggyCommonRecyclerView y;
    public in.swiggy.android.instamart_widgets.pdp.tabular.a z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.instamart_widgets.e.content_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, null, D);
        View view2 = (View) objArrX[5];
        DlsTextView dlsTextView = (DlsTextView) objArrX[3];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[4];
        this.w = view2;
        this.x = dlsTextView;
        this.y = swiggyCommonRecyclerView;
        this.C = -1L;
        view2.setTag(null);
        dlsTextView.setTag(null);
        ((ConstraintLayout) objArrX[0]).setTag(null);
        View view3 = (View) objArrX[1];
        this.A = view3;
        view3.setTag(null);
        View view4 = (View) objArrX[2];
        this.B = view4;
        view4.setTag(null);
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
                this.C |= 1;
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
            this.C |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.instamart_widgets.pdp.tabular.a) obj;
        synchronized (this) {
            this.C |= 4;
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
        float f2;
        boolean z;
        boolean z2;
        TextStyleV2 textStyleV2;
        TextColor textColor;
        androidx.databinding.q qVar;
        HashMap map;
        float dimension;
        HashMap map2;
        String str;
        TextStyleV2 textStyleV3;
        boolean z3;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.instamart_widgets.pdp.tabular.a aVar = this.z;
        long j6 = 15 & j2;
        float f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        boolean z4 = false;
        String str2 = null;
        if (j6 != 0) {
            long j7 = j2 & 12;
            if (j7 != 0) {
                if (aVar != null) {
                    z3 = aVar.f54838e;
                    map2 = aVar.f54844k;
                    str = aVar.f54842i;
                } else {
                    z3 = false;
                    map2 = null;
                    str = null;
                }
                if (j7 != 0) {
                    j2 |= z3 ? 2720L : 1360L;
                }
                SwiggyCommonRecyclerView swiggyCommonRecyclerView = this.y;
                if (z3) {
                    resources = swiggyCommonRecyclerView.getResources();
                    j4 = 14;
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_0dp;
                } else {
                    j4 = 14;
                    resources = swiggyCommonRecyclerView.getResources();
                    i2 = in.swiggy.android.commonsui.ui.g.dimen_16dp;
                }
                float dimension2 = resources.getDimension(i2);
                textColor = z3 ? TextColor.TEXT_COLOR_HIGH_EMPHASIS : TextColor.TEXT_COLOR_MED_EMPHASIS;
                z2 = !z3;
                textStyleV3 = z3 ? TextStyleV2.BODY3_NEUTRAL_MEDIUM : TextStyleV2.BODY3_NEUTRAL_BOLD;
                j5 = 13;
                dimension = this.x.getResources().getDimension(z3 ? in.swiggy.android.commonsui.ui.g.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_16dp);
                boolean z5 = z3;
                f3 = dimension2;
                z = z5;
            } else {
                j3 = 0;
                j4 = 14;
                j5 = 13;
                dimension = 0.0f;
                z = false;
                z2 = false;
                map2 = null;
                str = null;
                textColor = null;
                textStyleV3 = null;
            }
            if ((j2 & j5) != j3) {
                qVar = aVar != null ? aVar.f54843j : null;
                T(0, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j4) != j3) {
                ObservableBoolean observableBoolean = aVar != null ? aVar.f54841h : null;
                R(1, observableBoolean);
                if (observableBoolean != null) {
                    z4 = observableBoolean.b;
                }
            }
            map = map2;
            str2 = str;
            f2 = f3;
            textStyleV2 = textStyleV3;
            f3 = dimension;
        } else {
            j3 = 0;
            j4 = 14;
            j5 = 13;
            f2 = 0.0f;
            z = false;
            z2 = false;
            textStyleV2 = null;
            textColor = null;
            qVar = null;
            map = null;
        }
        if ((j2 & j4) != j3) {
            com.facebook.appevents.c.z0(this.w, z4);
        }
        if ((12 & j2) != j3) {
            in.swiggy.android.network.interceptors.v.E(this.x, f3);
            com.bumptech.glide.d.y0(this.x, str2);
            in.swiggy.android.commons.utils.c.X(this.x, textStyleV2);
            this.x.setTextColor(textColor);
            com.facebook.appevents.c.z0(this.A, z2);
            com.facebook.appevents.c.z0(this.B, z);
            in.swiggy.android.network.interceptors.v.B(this.y, f2);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, BusinessLine.Instamart, false, null);
        }
        if ((j2 & j5) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 8L;
        }
        C();
    }
}
