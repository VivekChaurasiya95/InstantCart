package in.swiggy.android.commonapp.databinding;

import android.text.Spannable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class r5 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public final FrameLayout A;
    public final p6 B;
    public long C;
    public final SwiggyTextView w;
    public final SwiggyTextView x;
    public final SwiggyTextView y;
    public in.swiggy.android.mvvm.viewmodels.account.n z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        D = zVar;
        zVar.Q(1, new String[]{"share_address_info_card_additional_info"}, new int[]{5}, new int[]{in.swiggy.android.commonapp.i.share_address_info_card_additional_info});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, D, null);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[3];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[4];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[2];
        this.w = swiggyTextView;
        this.x = swiggyTextView2;
        this.y = swiggyTextView3;
        this.C = -1L;
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        this.A = frameLayout;
        frameLayout.setTag(null);
        p6 p6Var = (p6) objArrX[5];
        this.B = p6Var;
        if (p6Var != null) {
            p6Var.f10148k = this;
        }
        linearLayout.setTag(null);
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
        swiggyTextView3.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        if (i2 != 0) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.C |= 1;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        in.swiggy.android.mvvm.viewmodels.account.n nVar = (in.swiggy.android.mvvm.viewmodels.account.n) obj;
        R(0, nVar);
        this.z = nVar;
        synchronized (this) {
            this.C |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        String str;
        Spannable spannable;
        String str2;
        Spannable spannable2;
        int i2;
        boolean z;
        int i3;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.mvvm.viewmodels.account.n nVar = this.z;
        long j3 = j2 & 3;
        int i4 = 0;
        String str3 = null;
        if (j3 != 0) {
            if (nVar != null) {
                str3 = nVar.B;
                str = nVar.v;
                spannable = nVar.x;
                z = nVar.z;
                i3 = nVar.A;
                spannable2 = nVar.w;
            } else {
                z = false;
                i3 = 0;
                str = null;
                spannable = null;
                spannable2 = null;
            }
            if (j3 != 0) {
                j2 |= z ? 40L : 20L;
            }
            i4 = z ? 0 : 8;
            dimension = this.x.getResources().getDimension(z ? in.swiggy.android.commonapp.f.dimen_0dp : in.swiggy.android.commonsui.ui.g.dimen_12dp);
            str2 = str3;
            i2 = i4;
            i4 = i3;
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            str = null;
            spannable = null;
            str2 = null;
            spannable2 = null;
            i2 = 0;
        }
        if ((j2 & 3) != 0) {
            kotlin.jvm.internal.m.X(this.A, i4);
            kotlin.jvm.internal.m.d(this.B.f10142e, i2);
            this.B.Z(nVar);
            com.bumptech.glide.d.y0(this.w, spannable2);
            com.bumptech.glide.d.y0(this.x, spannable);
            kotlin.jvm.internal.m.e0(this.x, dimension);
            com.bumptech.glide.d.y0(this.y, str);
            if (androidx.databinding.z.p >= 4) {
                this.y.setContentDescription(str2);
            }
        }
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 2L;
        }
        this.B.t();
        C();
    }
}
