package in.swiggy.android.restaurantlistingpage.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableFloat;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dash.tracking.m;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.feature.landing.viewmodel.k0;
import in.swiggy.android.feature.search.j0;
import in.swiggy.android.foodcartcommons.d;
import in.swiggy.android.listingkit.f;
import in.swiggy.android.mxn.databinding.c1;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.restaurantlistingpage.c;
import in.swiggy.android.restaurantlistingpage.e;
import in.swiggy.android.restaurantlistingpage.i;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import in.swiggy.android.tejas.feature.listing.repeatitem.model.HorizontalDishItemEntity;
import in.swiggy.android.tejas.feature.listing.restaurantcollection.model.RestaurantCollectionCtaItem;
import in.swiggy.android.view.SwiggyImageView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.u;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends z {
    public static final androidx.work.impl.model.z G;
    public static final SparseIntArray H;
    public final DlsTextView A;
    public final RecyclerView B;
    public final DlsTextView C;
    public i D;
    public c1 E;
    public long F;
    public final SwiggyImageView w;
    public final in.swiggy.android.foodcartcommons.databinding.a x;
    public final CardView y;
    public final ConstraintLayout z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(9);
        G = zVar;
        zVar.Q(0, new String[]{"food_cart_crouton_wrapper"}, new int[]{7}, new int[]{d.food_cart_crouton_wrapper});
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(c.rest_listing_layout, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = z.x(gVar, view, 9, G, H);
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        in.swiggy.android.foodcartcommons.databinding.a aVar = (in.swiggy.android.foodcartcommons.databinding.a) objArrX[7];
        CardView cardView = (CardView) objArrX[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[4];
        RecyclerView recyclerView = (RecyclerView) objArrX[6];
        FrameLayout frameLayout = (FrameLayout) objArrX[0];
        DlsTextView dlsTextView2 = (DlsTextView) objArrX[3];
        this.w = swiggyImageView;
        this.x = aVar;
        this.y = cardView;
        this.z = constraintLayout;
        this.A = dlsTextView;
        this.B = recyclerView;
        this.C = dlsTextView2;
        this.F = -1L;
        swiggyImageView.setTag(null);
        if (aVar != null) {
            aVar.f10148k = this;
        }
        cardView.setTag(null);
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
        recyclerView.setTag(null);
        frameLayout.setTag(null);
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
                this.F |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.F |= 16;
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
            this.F |= 32;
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
        i iVar = (i) obj;
        R(1, iVar);
        this.D = iVar;
        synchronized (this) {
            this.F |= 2;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:93:0x015d  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        float f2;
        k0 k0Var;
        c1 c1Var;
        m mVar;
        String string;
        f fVar;
        String str;
        ArrayList arrayList;
        HashMap map;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        k0 k0Var2;
        HashMap mapB;
        c1 c1Var2;
        dagger.a aVar;
        synchronized (this) {
            j2 = this.F;
            this.F = 0L;
        }
        i iVar = this.D;
        long j5 = 111 & j2;
        long j6 = 66;
        long j7 = 67;
        long j8 = 74;
        float f3 = b.DEFAULT_ASPECT_RATIO;
        if (j5 != 0) {
            long j9 = j2 & 74;
            if (j9 != 0) {
                k0Var2 = iVar != null ? iVar.O : null;
                j3 = 98;
                ObservableBoolean observableBoolean = k0Var2 != null ? k0Var2.k2 : null;
                R(3, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j9 != 0) {
                    j2 |= z ? 256L : 128L;
                }
                i3 = z ? 0 : 8;
            } else {
                j3 = 98;
                i3 = 0;
                k0Var2 = null;
            }
            if ((j2 & 67) == 0) {
                i4 = 0;
            } else {
                ObservableInt observableInt = iVar != null ? iVar.Q : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i4 = observableInt.b;
                } else {
                    i4 = 0;
                }
            }
            if ((j2 & 66) != 0) {
                if (iVar != null) {
                    mVar = iVar.W;
                    j4 = 70;
                    i5 = iVar.T;
                    Serializable serializable = iVar.E;
                    if ((serializable instanceof HorizontalDishItemEntity ? (HorizontalDishItemEntity) serializable : null) != null) {
                        string = iVar.f4().getString(e.go_to_orders_for);
                    } else {
                        string = (serializable instanceof RestaurantCollectionCtaItem ? (RestaurantCollectionCtaItem) serializable : null) != null ? iVar.f4().getString(e.not_delivering) : "";
                    }
                    fVar = iVar.V;
                    aVar = iVar.N;
                    if (aVar == null) {
                        Intrinsics.l("searchViewProvider");
                        throw null;
                    }
                    i6 = iVar.S;
                    HashMap map2 = iVar.F;
                    if (map2 == null || (str = (String) map2.get("query")) == null) {
                        str = "";
                    }
                    arrayList = iVar.P;
                    c1Var2 = this.E;
                    if (c1Var2 == null) {
                        c1Var2 = new c1(19);
                        this.E = c1Var2;
                    }
                    c1Var2.b = iVar;
                } else {
                    j2 = j2;
                    j4 = 70;
                    c1Var2 = null;
                    mVar = null;
                    string = null;
                    fVar = null;
                    aVar = null;
                    str = null;
                    arrayList = null;
                    i5 = 0;
                    i6 = 0;
                }
                j0 j0Var = aVar != null ? (j0) aVar.get() : null;
                mapB = j0Var != null ? j0Var.b() : null;
            } else {
                j2 = j2;
                j6 = 66;
                j7 = 67;
                j8 = 74;
                j4 = 70;
                mapB = null;
                c1Var2 = null;
                mVar = null;
                string = null;
                fVar = null;
                str = null;
                arrayList = null;
                i5 = 0;
                i6 = 0;
            }
            if ((j2 & j4) != 0) {
                ObservableFloat observableFloat = iVar != null ? iVar.U : null;
                R(2, observableFloat);
                if (observableFloat != null) {
                    f3 = observableFloat.b;
                }
            }
            if ((j2 & j3) == 0) {
                map = mapB;
                j2 = j2;
                k0 k0Var3 = k0Var2;
                c1Var = c1Var2;
                k0Var = k0Var3;
                f2 = f3;
                i2 = 0;
            } else {
                ObservableInt observableInt2 = iVar != null ? iVar.R : null;
                R(5, observableInt2);
                if (observableInt2 != null) {
                    i2 = observableInt2.b;
                    map = mapB;
                    j2 = j2;
                    k0 k0Var4 = k0Var2;
                    c1Var = c1Var2;
                    k0Var = k0Var4;
                    f2 = f3;
                } else {
                    map = mapB;
                    j2 = j2;
                    k0 k0Var5 = k0Var2;
                    c1Var = c1Var2;
                    k0Var = k0Var5;
                    f2 = f3;
                    i2 = 0;
                }
            }
        } else {
            j6 = 66;
            j7 = 67;
            j8 = 74;
            j3 = 98;
            j4 = 70;
            f2 = 0.0f;
            k0Var = null;
            c1Var = null;
            mVar = null;
            string = null;
            fVar = null;
            str = null;
            arrayList = null;
            map = null;
            i2 = 0;
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        }
        if ((j2 & j6) != 0) {
            com.facebook.appevents.c.o0(this.w, c1Var);
            this.x.Z(k0Var);
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.y, i6, i5);
            com.bumptech.glide.d.y0(this.A, str);
            com.facebook.appevents.c.q0(this.B, mVar);
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.B, arrayList);
            in.swiggy.android.commonsui.bindingadapters.g.o0(this.B, fVar);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.B, map, true, false, null, null, 0, 0, null, false, null);
            com.bumptech.glide.d.y0(this.C, string);
        }
        if ((j2 & j8) != 0) {
            kotlin.jvm.internal.m.d(this.x.f10142e, i3);
        }
        if ((j2 & j4) != 0) {
            this.y.setCardElevation(f2);
        }
        if ((j2 & 64) != 0) {
            u.h(this.z, true, false, false);
            RecyclerView recyclerView = this.B;
            recyclerView.getClass();
            recyclerView.setOnTouchListener(new in.swiggy.android.a(11));
        }
        if ((j2 & j3) != 0) {
            v.A(this.B, i2);
        }
        if ((j2 & j7) != 0) {
            androidx.compose.foundation.text.contextmenu.internal.z.L(this.B, i4);
        }
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.F != 0) {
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
            this.F = 64L;
        }
        this.x.t();
        C();
    }
}
