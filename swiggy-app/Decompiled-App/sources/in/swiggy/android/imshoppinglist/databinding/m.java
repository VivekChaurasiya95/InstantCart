package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.cardview.widget.CardView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commonsui.view.SwiggyCommonRecyclerView;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class m extends z {
    public static final androidx.work.impl.model.z E;
    public static final SparseIntArray F;
    public ShoppingListV2FragmentViewModel A;
    public final AppCompatImageView B;
    public final View C;
    public long D;
    public final ComposeView w;
    public final CardView x;
    public final k y;
    public final SwiggyCommonRecyclerView z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(8);
        E = zVar;
        zVar.Q(0, new String[]{"layout_shopping_list_fragment_header"}, new int[]{5}, new int[]{in.swiggy.android.imshoppinglist.e.layout_shopping_list_fragment_header});
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.rvContainer, 6);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.add_to_cart_button, 7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 8, E, F);
        ComposeView composeView = (ComposeView) objArrX[7];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        CardView cardView = (CardView) objArrX[4];
        k kVar = (k) objArrX[5];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[2];
        this.w = composeView;
        this.x = cardView;
        this.y = kVar;
        this.z = swiggyCommonRecyclerView;
        this.D = -1L;
        constraintLayout.setTag(null);
        cardView.setTag(null);
        if (kVar != null) {
            kVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.B = appCompatImageView;
        appCompatImageView.setTag(null);
        View view2 = (View) objArrX[3];
        this.C = view2;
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
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.D |= 8;
            }
            return true;
        }
        if (i2 != 4) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.A = (ShoppingListV2FragmentViewModel) obj;
        synchronized (this) {
            this.D |= 32;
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
        boolean z;
        boolean z2;
        boolean z3;
        androidx.databinding.q qVar;
        String str;
        ObservableBoolean observableBoolean;
        HashMap map;
        boolean z4;
        HashMap map2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.A;
        if ((126 & j2) != 0) {
            if ((j2 & 100) != 0) {
                qVar = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.H : null;
                T(2, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & 96) == 0 || shoppingListV2FragmentViewModel == null) {
                j3 = 128;
                str = null;
                map2 = null;
            } else {
                str = (String) shoppingListV2FragmentViewModel.A.getF87262a();
                j3 = 128;
                map2 = (HashMap) shoppingListV2FragmentViewModel.N.getF87262a();
            }
            long j5 = j2 & 120;
            j4 = FileUtils.ONE_KB;
            if (j5 != 0) {
                ObservableBoolean observableBoolean2 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.I : null;
                R(3, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j5 != 0) {
                    j2 = z ? j2 | FileUtils.ONE_KB : j2 | 512;
                }
            } else {
                z = false;
            }
            long j6 = j2 & 114;
            if (j6 != 0) {
                observableBoolean = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.F : null;
                R(4, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z3 = !z2;
                if (j6 != 0) {
                    j2 = !z2 ? j2 | 256 : j2 | j3;
                }
                map = map2;
            } else {
                z2 = false;
                z3 = false;
                map = map2;
                observableBoolean = null;
            }
        } else {
            j3 = 128;
            j4 = FileUtils.ONE_KB;
            z = false;
            z2 = false;
            z3 = false;
            qVar = null;
            str = null;
            observableBoolean = null;
            map = null;
        }
        if ((j2 & j4) != 0) {
            if (shoppingListV2FragmentViewModel != null) {
                observableBoolean = shoppingListV2FragmentViewModel.F;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            z3 = !z2;
            if ((j2 & 114) != 0) {
                j2 = !z2 ? j2 | 256 : j2 | j3;
            }
        }
        long j7 = j2 & 120;
        boolean z5 = (j7 == 0 || !z) ? false : z3;
        if ((j2 & 256) != 0) {
            ObservableField observableField = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.J : null;
            R(1, observableField);
            z4 = !z.G(observableField != null ? (Boolean) observableField.e() : null);
        } else {
            z4 = false;
        }
        long j8 = j2 & 114;
        if (j8 == 0 || !z3) {
            z4 = false;
        }
        if (j7 != 0) {
            com.facebook.appevents.c.z0(this.x, z5);
            com.facebook.appevents.c.z0(this.C, z5);
        }
        if ((j2 & 96) != 0) {
            this.y.Z(shoppingListV2FragmentViewModel);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.z, map, true, false, null, null, 0, 0, null, false, null);
            com.google.android.play.core.splitinstall.l.K(this.B, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((64 & j2) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.z, false);
        }
        if ((j2 & 100) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.z, qVar);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.B, z4);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 64L;
        }
        this.y.t();
        C();
    }
}
