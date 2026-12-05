package in.swiggy.android.mxn.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextStyleV2;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class s extends androidx.databinding.z {
    public static final SparseIntArray D;
    public final DlsTextView A;
    public in.swiggy.android.mxn.coloredChips.e B;
    public long C;
    public final RecyclerView w;
    public final ConstraintLayout x;
    public final AppCompatImageView y;
    public final Space z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.mxn.k.headerBarrier, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, D);
        RecyclerView recyclerView = (RecyclerView) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        Space space = (Space) objArrX[3];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        this.w = recyclerView;
        this.x = constraintLayout;
        this.y = appCompatImageView;
        this.z = space;
        this.A = dlsTextView;
        this.C = -1L;
        recyclerView.setTag(null);
        constraintLayout.setTag(null);
        appCompatImageView.setTag(null);
        space.setTag(null);
        dlsTextView.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.mxn.coloredChips.e) obj;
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
        long j3;
        float f2;
        long j4;
        Drawable drawable;
        int i2;
        Drawable drawable2;
        HashMap map;
        String str;
        ArrayList arrayList;
        androidx.recyclerview.widget.b1 b1Var;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        boolean z2;
        TextStyleV2 textStyleV2;
        float f3;
        float f4;
        int i7;
        ArrayList arrayList2;
        androidx.recyclerview.widget.b1 b1Var2;
        int i8;
        int i9;
        int i10;
        boolean z3;
        String str2;
        Integer num;
        TextStyleV2 textStyleV3;
        synchronized (this) {
            j2 = this.C;
            j3 = 0;
            this.C = 0L;
        }
        in.swiggy.android.mxn.coloredChips.e eVar = this.B;
        long j5 = 3;
        long j6 = j2 & 3;
        if (j6 != 0) {
            HashMap map2 = (HashMap) in.swiggy.android.mxn.grid.nativemxn.g.f59456h.getF87262a();
            if (eVar != null) {
                z3 = eVar.f58396m;
                str2 = eVar.f58395l;
                num = eVar.t;
                textStyleV3 = eVar.r;
                arrayList2 = eVar.u;
                b1Var2 = (androidx.recyclerview.widget.b1) eVar.s.getF87262a();
                i8 = eVar.n;
                i9 = eVar.q;
                i10 = eVar.p;
                i7 = eVar.o;
            } else {
                i7 = 0;
                arrayList2 = null;
                b1Var2 = null;
                i8 = 0;
                i9 = 0;
                i10 = 0;
                z3 = false;
                str2 = null;
                num = null;
                textStyleV3 = null;
            }
            if (j6 != 0) {
                j2 |= z3 ? 2728L : 1364L;
            }
            boolean z4 = !z3;
            RecyclerView recyclerView = this.w;
            float dimension = z3 ? recyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : recyclerView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            Drawable drawableQ = z3 ? com.bumptech.glide.e.q(this.x.getContext(), in.swiggy.android.mxn.j.bg_food_gradient_searches_widget) : null;
            RecyclerView recyclerView2 = this.w;
            float dimension2 = z3 ? recyclerView2.getResources().getDimension(in.swiggy.android.mxn.i.dimen_16dp) : recyclerView2.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_8dp);
            RecyclerView recyclerView3 = this.w;
            float dimension3 = z3 ? recyclerView3.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_0dp) : recyclerView3.getResources().getDimension(in.swiggy.android.commonsui.ui.g.margin_16dp);
            AppCompatImageView appCompatImageView = this.y;
            Drawable drawableQ2 = z3 ? com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.mxn.j.ai_branding_icon_glow) : com.bumptech.glide.e.q(appCompatImageView.getContext(), in.swiggy.android.mxn.j.ai_icon);
            int iF = androidx.databinding.z.F(num);
            String str3 = str2;
            z = z4;
            str = str3;
            i5 = i10;
            textStyleV2 = textStyleV3;
            arrayList = arrayList2;
            i6 = iF;
            drawable = drawableQ;
            b1Var = b1Var2;
            z2 = z3;
            i2 = i7;
            i4 = i9;
            map = map2;
            i3 = i8;
            drawable2 = drawableQ2;
            f2 = dimension3;
            f4 = dimension;
            j4 = j2;
            f3 = dimension2;
        } else {
            j3 = 0;
            j5 = 3;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            j4 = j2;
            drawable = null;
            i2 = 0;
            drawable2 = null;
            map = null;
            str = null;
            arrayList = null;
            b1Var = null;
            i3 = 0;
            i4 = 0;
            z = false;
            i5 = 0;
            i6 = 0;
            z2 = false;
            textStyleV2 = null;
            f3 = 0.0f;
            f4 = 0.0f;
        }
        if ((j4 & j5) != j3) {
            String str4 = str;
            kotlin.jvm.internal.m.i0(this.w, f2);
            in.swiggy.android.network.interceptors.v.A(this.w, f3);
            kotlin.jvm.internal.m.f0(this.w, f4);
            this.w.setClipToPadding(z);
            RecyclerView recyclerView4 = this.w;
            recyclerView4.getClass();
            ViewGroup.LayoutParams layoutParams = recyclerView4.getLayoutParams();
            androidx.constraintlayout.widget.e eVar2 = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
            if (eVar2 != null) {
                eVar2.t = z2 ? 0 : in.swiggy.android.mxn.k.leadingIcon;
                recyclerView4.setLayoutParams(eVar2);
            }
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.w, arrayList);
            _COROUTINE.a.E(this.w, b1Var);
            in.swiggy.android.mvvm.bindingadapters.b.J0(this.w, map, i6, false);
            kotlin.jvm.internal.m.j0(this.x, i3);
            this.x.setBackground(drawable);
            kotlin.jvm.internal.m.j0(this.y, i5);
            com.facebook.appevents.c.k0(this.y, i2);
            com.facebook.appevents.c.l0(this.y, i2);
            this.y.setImageDrawable(drawable2);
            com.facebook.appevents.c.l0(this.z, i4);
            this.A.setText(str4);
            in.swiggy.android.commons.utils.c.X(this.A, textStyleV2);
            if (androidx.databinding.z.p >= 21) {
                this.x.setClipToOutline(z2);
            }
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
            this.C = 2L;
        }
        C();
    }
}
