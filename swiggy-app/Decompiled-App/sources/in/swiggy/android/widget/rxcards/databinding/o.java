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
public final class o extends z {
    public static final androidx.work.impl.model.z D;
    public static final SparseIntArray E;
    public final SwiggyTextView A;
    public in.swiggy.android.widget.commons.offers.b B;
    public long C;
    public final LinearLayout w;
    public final in.swiggy.android.widget.commons.databinding.f x;
    public final SwiggyTextView y;
    public final SwiggyTextView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        D = zVar;
        zVar.Q(0, new String[]{"offer_tag_layout"}, new int[]{5}, new int[]{in.swiggy.android.widget.commons.g.offer_tag_layout});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.widget.rxcards.e.offer_container, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(androidx.databinding.g gVar, View view) {
        super(1, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, D, E);
        LinearLayout linearLayout = (LinearLayout) objArrX[1];
        in.swiggy.android.widget.commons.databinding.f fVar = (in.swiggy.android.widget.commons.databinding.f) objArrX[5];
        SwiggyTextView swiggyTextView = (SwiggyTextView) objArrX[2];
        SwiggyTextView swiggyTextView2 = (SwiggyTextView) objArrX[4];
        SwiggyTextView swiggyTextView3 = (SwiggyTextView) objArrX[3];
        this.w = linearLayout;
        this.x = fVar;
        this.y = swiggyTextView;
        this.z = swiggyTextView2;
        this.A = swiggyTextView3;
        this.C = -1L;
        ((LinearLayout) objArrX[0]).setTag(null);
        linearLayout.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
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
        this.B = bVar;
        synchronized (this) {
            this.C |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        String str;
        Font font;
        Font font2;
        in.swiggy.android.widget.commons.offers.d dVar;
        String str2;
        String str3;
        Drawable drawable;
        int i2;
        int iN;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        boolean z2;
        int iN2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.widget.commons.offers.b bVar = this.B;
        long j3 = j2 & 6;
        if (j3 == 0 || bVar == null) {
            str = null;
            font = null;
            font2 = null;
            dVar = null;
            str2 = null;
            str3 = null;
            drawable = null;
            i2 = 0;
            iN = 0;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            z2 = false;
        } else {
            Font font3 = !bVar.f69608e ? Font.DLSGilroyBold : Font.DLSGilroyRegular;
            int iN3 = bVar.b.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            boolean z3 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar = bVar.b;
            int iN4 = !z3 ? kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp) : kVar.n(in.swiggy.android.commonsui.ui.g.dimen_13dp);
            in.swiggy.android.widget.commons.offers.d dVar2 = bVar.p;
            boolean z4 = bVar.r;
            String str4 = bVar.f69612i;
            boolean z5 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar2 = bVar.b;
            int iN5 = !z5 ? kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar2.n(in.swiggy.android.commonsui.ui.g.dimen_3dp);
            in.swiggy.android.mvvm.services.k kVar3 = bVar.b;
            if (bVar.f69608e) {
                iN2 = kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_5dp);
            } else {
                iN2 = !bVar.r ? kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar3.n(in.swiggy.android.commonsui.ui.g.dimen_1dp);
            }
            String str5 = bVar.f69611h;
            int i8 = bVar.f69616m;
            Drawable drawable2 = bVar.o;
            boolean z6 = bVar.f69608e;
            in.swiggy.android.mvvm.services.k kVar4 = bVar.b;
            iN = !z6 ? kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_2dp) : kVar4.n(in.swiggy.android.commonsui.ui.g.dimen_6dp);
            boolean z7 = bVar.f69606c;
            String str6 = bVar.f69614k;
            i2 = bVar.s;
            font = bVar.q;
            font2 = font3;
            str = str6;
            z2 = z4;
            dVar = dVar2;
            i4 = iN4;
            i3 = iN3;
            int i9 = iN5;
            str2 = str4;
            z = z7;
            drawable = drawable2;
            i7 = i8;
            str3 = str5;
            i6 = iN2;
            i5 = i9;
        }
        if (j3 != 0) {
            float f2 = iN;
            in.swiggy.android.network.interceptors.v.E(this.w, f2);
            in.swiggy.android.network.interceptors.v.F(this.w, i6);
            in.swiggy.android.network.interceptors.v.B(this.w, f2);
            in.swiggy.android.network.interceptors.v.A(this.w, i5);
            this.w.setBackground(drawable);
            com.facebook.appevents.c.z0(this.x.f10142e, z);
            this.x.Z(dVar);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.y, font);
            kotlin.jvm.internal.m.f0(this.y, i2);
            com.bumptech.glide.d.y0(this.y, str3);
            this.y.setTextColor(i7);
            this.y.setTextSize(0, i4);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.z, font2);
            com.bumptech.glide.d.y0(this.z, str);
            this.z.setTextColor(i7);
            float f3 = i3;
            this.z.setTextSize(0, f3);
            com.facebook.appevents.c.z0(this.z, false);
            androidx.compose.foundation.text.contextmenu.internal.z.Q(this.A, font2);
            com.bumptech.glide.d.y0(this.A, str2);
            this.A.setTextColor(i7);
            this.A.setTextSize(0, f3);
            com.facebook.appevents.c.z0(this.A, z2);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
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
            this.C = 4L;
        }
        this.x.t();
        C();
    }
}
