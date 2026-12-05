package in.swiggy.android.dish.databinding;

import android.view.View;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableFloat;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public in.swiggy.android.dish.dishviewmodels.c0 A;
    public p B;
    public long C;
    public final q w;
    public final CardView x;
    public final in.swiggy.android.widget.restaurant.commons.databinding.i y;
    public final View z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        D = zVar;
        zVar.Q(1, new String[]{"layout_dish_v4_info_restaurant_view", "item_dish_v4_info_dish_only"}, new int[]{3, 4}, new int[]{in.swiggy.android.widget.restaurant.commons.f.layout_dish_v4_info_restaurant_view, in.swiggy.android.dish.h.item_dish_v4_info_dish_only});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(androidx.databinding.g gVar, View view) {
        super(4, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, D, null);
        q qVar = (q) objArrX[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[1];
        CardView cardView = (CardView) objArrX[0];
        in.swiggy.android.widget.restaurant.commons.databinding.i iVar = (in.swiggy.android.widget.restaurant.commons.databinding.i) objArrX[3];
        View view2 = (View) objArrX[2];
        this.w = qVar;
        this.x = cardView;
        this.y = iVar;
        this.z = view2;
        this.C = -1L;
        if (qVar != null) {
            qVar.f10148k = this;
        }
        constraintLayout.setTag(null);
        cardView.setTag(null);
        if (iVar != null) {
            iVar.f10148k = this;
        }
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
                this.C |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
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
            this.C |= 8;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (in.swiggy.android.dish.dishviewmodels.c0) obj;
        synchronized (this) {
            this.C |= 16;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00a9  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        in.swiggy.android.dish.dishviewmodels.t tVar;
        long j4;
        long j5;
        long j6;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        Integer num;
        p pVar;
        in.swiggy.android.widget.restaurant.commons.k kVar;
        float f2;
        float f3;
        float dimension;
        float f4;
        MenuItem menuItem;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.dish.dishviewmodels.c0 c0Var = this.A;
        if ((54 & j2) != 0) {
            long j7 = j2 & 48;
            tVar = null;
            j4 = 52;
            if (j7 != 0) {
                if (c0Var != null) {
                    z = c0Var.p1;
                    menuItem = c0Var.f43692j;
                    j5 = 50;
                    pVar = this.B;
                    if (pVar == null) {
                        pVar = new p(1);
                        this.B = pVar;
                    }
                    pVar.b = c0Var;
                    i2 = c0Var.d3;
                    j6 = 512;
                    i3 = c0Var.c3;
                    kVar = c0Var.h3;
                    if (kVar == null) {
                        Intrinsics.l("restaurantDetailsDataModel");
                        throw null;
                    }
                } else {
                    j5 = 50;
                    j6 = 512;
                    z = false;
                    i2 = 0;
                    i3 = 0;
                    menuItem = null;
                    pVar = null;
                    kVar = null;
                }
                if (j7 != 0) {
                    j2 |= z ? 128L : 64L;
                }
                dimension = this.x.getResources().getDimension(z ? in.swiggy.android.dls.h.spacing_medium : in.swiggy.android.commonsui.ui.g.dimen_0dp);
                z2 = menuItem != null ? menuItem.mIsInStock : false;
                if ((j2 & 48) != 0) {
                    j2 = z2 ? j2 | j6 : j2 | 256;
                }
            } else {
                j5 = 50;
                j6 = 512;
                z = false;
                z2 = false;
                i2 = 0;
                i3 = 0;
                pVar = null;
                kVar = null;
                dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            }
            if ((j2 & j5) == 0) {
                f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            } else {
                ObservableFloat observableFloat = c0Var != null ? c0Var.e3 : null;
                R(1, observableFloat);
                if (observableFloat != null) {
                    f4 = observableFloat.b;
                } else {
                    f4 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                }
            }
            if ((j2 & 52) != 0) {
                ObservableField observableField = c0Var != null ? c0Var.N2 : null;
                j3 = 48;
                R(2, observableField);
                if (observableField != null) {
                    num = (Integer) observableField.e();
                    float f5 = f4;
                    f3 = dimension;
                    f2 = f5;
                }
            } else {
                j3 = 48;
            }
            float f6 = f4;
            f3 = dimension;
            f2 = f6;
            num = null;
        } else {
            j3 = 48;
            tVar = null;
            j4 = 52;
            j5 = 50;
            j6 = 512;
            z = false;
            z2 = false;
            i2 = 0;
            i3 = 0;
            num = null;
            pVar = null;
            kVar = null;
            f2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
            f3 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        in.swiggy.android.dish.dishviewmodels.t tVar2 = ((j2 & j6) == 0 || c0Var == null) ? tVar : new in.swiggy.android.dish.dishviewmodels.t(c0Var, 0);
        long j8 = j2 & j3;
        if (j8 != 0 && z2) {
            tVar = tVar2;
        }
        in.swiggy.android.dish.dishviewmodels.t tVar3 = tVar;
        if (j8 != 0) {
            this.w.Z(c0Var);
            kotlin.jvm.internal.m.e0(this.x, f3);
            CardView cardView = this.x;
            cardView.getClass();
            androidx.core.view.x0.o(cardView, new in.swiggy.android.commonsui.bindingadapters.n(0, tVar3, pVar));
            androidx.compose.foundation.text.contextmenu.internal.z.a0(this.x, i3, i2);
            com.facebook.appevents.c.z0(this.y.f10142e, z);
            this.y.Z(kVar);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & j5) != 0) {
            this.x.setCardElevation(f2);
        }
        if ((j2 & j4) != 0) {
            in.swiggy.android.widget.rxcards.viewmodels.rig.o.R(this.x, num);
        }
        this.y.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.y.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 32L;
        }
        this.y.t();
        this.w.t();
        C();
    }
}
