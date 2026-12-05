package in.swiggy.android.widget.rxcards.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.commonsui.view.fonts.Font;
import in.swiggy.android.view.SwiggyTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class p extends z {
    public static final androidx.work.impl.model.z C;
    public static final SparseIntArray D;
    public in.swiggy.android.widget.commons.offers.b A;
    public long B;
    public final LinearLayout w;
    public final in.swiggy.android.widget.commons.databinding.f x;
    public final SwiggyTextView y;
    public final SwiggyTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(6);
        C = zVar;
        zVar.Q(0, new String[]{"offer_tag_layout"}, new int[]{4}, new int[]{in.swiggy.android.widget.commons.g.offer_tag_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.offer_container, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 6, C, D);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        in.swiggy.android.widget.commons.databinding.f fVar = (in.swiggy.android.widget.commons.databinding.f) objArrX[4];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[3];
        this.w = linearLayout;
        this.x = fVar;
        this.y = swiggyTextView;
        this.z = swiggyTextView2;
        this.B = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        linearLayout.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        swiggyTextView.setTag(null);
        swiggyTextView2.setTag(null);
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
            this.B |= 1;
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
        Z((in.swiggy.android.widget.commons.offers.b) obj);
        return true;
    }

    public final void Z(in.swiggy.android.widget.commons.offers.b bVar) {
        this.A = bVar;
        synchronized (this) {
            this.B |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        Font font;
        String str;
        Font font2;
        in.swiggy.android.widget.commons.offers.d dVar;
        Drawable drawable;
        String str2;
        int iN;
        int iN2;
        int i2;
        int i3;
        boolean z;
        int iN3;
        int iN4;
        int iN5;
        boolean z2;
        synchronized (this) {
            j2 = this.B;
            this.B = 0L;
        }
        in.swiggy.android.widget.commons.offers.b bVar = this.A;
        long j3 = j2 & 6;
        if (j3 == 0 || bVar == null) {
            font = null;
            str = null;
            font2 = null;
            dVar = null;
            drawable = null;
            str2 = null;
            iN = 0;
            iN2 = 0;
            i2 = 0;
            i3 = 0;
            z = false;
            iN3 = 0;
            iN4 = 0;
            iN5 = 0;
            z2 = false;
        } else {
            boolean z3 = bVar.f69608e;
            font = !z3 ? Font.DLSGilroyBold : Font.DLSGilroyRegular;
            i2 = bVar.t;
            i3 = bVar.f69616m;
            dVar = bVar.p;
            z = bVar.r;
            drawable = bVar.o;
            in.swiggy.android.mvvm.services.k kVar = bVar.b;
            iN2 = !z3 ? kVar.n(bVar.f69607d) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            boolean z4 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar2 = bVar.b;
            iN3 = !z4 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            iN4 = bVar.b.n(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            boolean z5 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar3 = bVar.b;
            iN5 = !z5 ? kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
            str2 = bVar.f69613j;
            z2 = bVar.f69606c;
            in.swiggy.android.mvvm.services.k kVar4 = bVar.b;
            if (bVar.f69608e) {
                iN = kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
            } else {
                iN = !bVar.r ? kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
            }
            font2 = bVar.q;
            str = bVar.f69611h;
        }
        if (j3 != 0) {
            float f2 = iN3;
            in.swiggy.android.network.interceptors.v.E(this.w, f2);
            in.swiggy.android.network.interceptors.v.F(this.w, iN);
            in.swiggy.android.network.interceptors.v.B(this.w, f2);
            in.swiggy.android.network.interceptors.v.A(this.w, iN5);
            this.w.setBackground(drawable);
            com.facebook.appevents.c.l0(this.w, i2);
            com.facebook.appevents.c.z0(this.x.f10142e, z2);
            this.x.Z(dVar);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.y, font2);
            com.bumptech.glide.d.y0(this.y, str);
            this.y.setTextColor(i3);
            this.y.setTextSize(0, iN2);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.z, font);
            com.bumptech.glide.d.y0(this.z, str2);
            this.z.setTextColor(i3);
            this.z.setTextSize(0, iN4);
            com.facebook.appevents.c.z0(this.z, z);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.B != 0) {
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
            this.B = 4L;
        }
        this.x.t();
        C();
    }
}
