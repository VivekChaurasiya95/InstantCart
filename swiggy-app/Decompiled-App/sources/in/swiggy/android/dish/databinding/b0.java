package in.swiggy.android.dish.databinding;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.dls.textview.TextColor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class b0 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z I;
    public static final SparseIntArray J;
    public final DlsTextView A;
    public final in.swiggy.android.widget.restaurant.commons.databinding.f B;
    public final ImageView C;
    public final in.swiggy.android.widget.restaurant.commons.databinding.r D;
    public final DlsTextView E;
    public in.swiggy.android.widget.restaurant.commons.k F;
    public final in.swiggy.android.widget.restaurant.commons.databinding.a G;
    public long H;
    public final ImageView w;
    public final ConstraintLayout x;
    public final DlsTextView y;
    public final AppCompatImageView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        I = zVar;
        zVar.Q(0, new String[]{"search_restaurant_rating_v4", "layout_cashback_and_freedel_offers", "layout_dish_search_v4_swiggy_one"}, new int[]{7, 8, 9}, new int[]{in.swiggy.android.widget.restaurant.commons.f.search_restaurant_rating_v4, in.swiggy.android.widget.restaurant.commons.f.layout_cashback_and_freedel_offers, in.swiggy.android.widget.restaurant.commons.f.layout_dish_search_v4_swiggy_one});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.f43724arrow, 10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 11, I, J);
        ImageView imageView = (ImageView) objArrX[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        DlsTextView dlsTextView = (DlsTextView) objArrX[6];
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[3];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[4];
        in.swiggy.android.widget.restaurant.commons.databinding.f fVar = (in.swiggy.android.widget.restaurant.commons.databinding.f) objArrX[9];
        ImageView imageView2 = (ImageView) objArrX[5];
        in.swiggy.android.widget.restaurant.commons.databinding.r rVar = (in.swiggy.android.widget.restaurant.commons.databinding.r) objArrX[7];
        DlsTextView dlsTextView3 = (DlsTextView) objArrX[2];
        this.w = imageView;
        this.x = constraintLayout;
        this.y = dlsTextView;
        this.z = appCompatImageView;
        this.A = dlsTextView2;
        this.B = fVar;
        this.C = imageView2;
        this.D = rVar;
        this.E = dlsTextView3;
        this.H = -1L;
        imageView.setTag(null);
        constraintLayout.setTag(null);
        in.swiggy.android.widget.restaurant.commons.databinding.a aVar = (in.swiggy.android.widget.restaurant.commons.databinding.a) objArrX[8];
        this.G = aVar;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        dlsTextView.setTag(null);
        appCompatImageView.setTag(null);
        dlsTextView2.setTag(null);
        if (fVar != null) {
            fVar.f10148k = this;
        }
        imageView2.setTag(null);
        if (rVar != null) {
            rVar.f10148k = this;
        }
        dlsTextView3.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.D.J(lifecycleOwner);
        this.G.J(lifecycleOwner);
        this.B.J(lifecycleOwner);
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
        this.F = kVar;
        synchronized (this) {
            this.H |= 8;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        float f2;
        float dimension;
        float f3;
        long j4;
        Drawable drawable;
        in.swiggy.android.widget.restaurant.commons.m mVar;
        boolean zF;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        Function0 function0;
        String str;
        TextColor textColor;
        in.swiggy.android.widget.restaurant.commons.commons.b bVar;
        String str2;
        String str3;
        TextColor textColor2;
        float dimension2;
        boolean zH;
        boolean z5;
        long j5;
        synchronized (this) {
            j2 = this.H;
            j3 = 0;
            this.H = 0L;
        }
        in.swiggy.android.widget.restaurant.commons.k kVar = this.F;
        long j6 = 28;
        long j7 = j2 & 28;
        long j8 = 24;
        float dimension3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j7 != 0) {
            long j9 = j2 & 24;
            if (j9 != 0) {
                if (kVar != null) {
                    drawable = (Drawable) kVar.B.getF87262a();
                    str = kVar.d0;
                    function0 = kVar.b;
                    textColor2 = kVar.e0;
                    str2 = kVar.f77218m;
                    mVar = kVar.u;
                    zH = kVar.h();
                    boolean z6 = kVar.U;
                    z4 = kVar.f0;
                    zF = kVar.f();
                    f3 = kVar.v;
                    bVar = kVar.T;
                    z3 = kVar.y.b && !kVar.f0;
                    z5 = z6;
                } else {
                    f3 = 0.0f;
                    z3 = false;
                    textColor2 = null;
                    str2 = null;
                    mVar = null;
                    zH = false;
                    z4 = false;
                    drawable = null;
                    bVar = null;
                    str = null;
                    function0 = null;
                    zF = false;
                    z5 = false;
                }
                if (j9 != 0) {
                    j5 = j2 | (z5 ? 1344L : 672L);
                } else {
                    j5 = j2;
                }
                DlsTextView dlsTextView = this.A;
                dimension2 = z5 ? dlsTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_5dp) : dlsTextView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_3dp);
                View view = this.f10142e;
                dimension3 = z5 ? view.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp) : view.getResources().getDimension(in.swiggy.android.dish.e.dimen_negative_1_5dp);
                AppCompatImageView appCompatImageView = this.z;
                boolean z7 = zH;
                dimension = z5 ? appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_2dp) : appCompatImageView.getResources().getDimension(in.swiggy.android.commonsui.ui.g.dimen_minus_1dp);
                j2 = j5;
                z2 = z5;
                z = z7;
            } else {
                j3 = 0;
                j6 = 28;
                j8 = 24;
                dimension = 0.0f;
                f3 = 0.0f;
                textColor2 = null;
                str2 = null;
                mVar = null;
                z2 = false;
                z4 = false;
                bVar = null;
                str = null;
                function0 = null;
                zF = false;
                z = false;
                z3 = false;
                dimension2 = 0.0f;
                dimension3 = 0.0f;
                drawable = null;
            }
            ObservableField observableField = kVar != null ? kVar.J : null;
            j4 = j2;
            R(2, observableField);
            str3 = observableField != null ? (String) observableField.e() : null;
            textColor = textColor2;
            f2 = dimension2;
        } else {
            j3 = 0;
            j6 = 28;
            j8 = 24;
            f2 = 0.0f;
            dimension = 0.0f;
            f3 = 0.0f;
            j4 = j2;
            drawable = null;
            mVar = null;
            zF = false;
            z = false;
            z2 = false;
            z3 = false;
            z4 = false;
            function0 = null;
            str = null;
            textColor = null;
            bVar = null;
            str2 = null;
            str3 = null;
        }
        if ((j4 & j8) != j3) {
            com.facebook.appevents.c.z0(this.w, z2);
            com.facebook.appevents.c.o0(this.x, function0);
            kotlin.jvm.internal.m.i0(this.G.f10142e, dimension3);
            this.G.Z(kVar);
            com.bumptech.glide.d.y0(this.y, str);
            com.facebook.appevents.c.z0(this.y, z4);
            this.y.setTextColor(textColor);
            com.facebook.appevents.c.v0(this.z, drawable);
            kotlin.jvm.internal.m.i0(this.z, dimension);
            com.facebook.appevents.c.z0(this.z, zF);
            kotlin.jvm.internal.m.i0(this.A, f2);
            com.facebook.appevents.c.z0(this.A, zF);
            kotlin.jvm.internal.m.j0(this.B.f10142e, f3);
            com.facebook.appevents.c.z0(this.B.f10142e, z);
            this.B.Z(mVar);
            com.facebook.appevents.c.z0(this.C, z3);
            this.D.Z(bVar);
            String str4 = str2;
            com.bumptech.glide.d.y0(this.E, str4);
            if (androidx.databinding.z.p >= 4) {
                this.E.setContentDescription(str4);
            }
        }
        if ((j4 & j6) != j3) {
            com.bumptech.glide.d.y0(this.A, str3);
        }
        this.D.h();
        this.G.h();
        this.B.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.D.p() || this.G.p() || this.B.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.H = 16L;
        }
        this.D.t();
        this.G.t();
        this.B.t();
        C();
    }
}
