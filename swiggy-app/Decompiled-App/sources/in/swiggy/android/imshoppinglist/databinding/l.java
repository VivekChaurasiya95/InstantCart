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
import in.swiggy.android.dls.icon.DlsIcon;
import in.swiggy.android.imshoppinglist.shoppingListV2.listing.fragment.ShoppingListV2FragmentViewModel;
import java.util.HashMap;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends z {
    public static final androidx.work.impl.model.z F;
    public static final SparseIntArray G;
    public final SwiggyCommonRecyclerView A;
    public ShoppingListV2FragmentViewModel B;
    public final AppCompatImageView C;
    public j D;
    public long E;
    public final ComposeView w;
    public final DlsIcon x;
    public final CardView y;
    public final k z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(7);
        F = zVar;
        zVar.Q(0, new String[]{"layout_shopping_list_fragment_header"}, new int[]{5}, new int[]{in.swiggy.android.imshoppinglist.e.layout_shopping_list_fragment_header});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.add_to_cart_button, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(androidx.databinding.g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 7, F, G);
        ComposeView composeView = (ComposeView) objArrX[6];
        DlsIcon dlsIcon = (DlsIcon) objArrX[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        CardView cardView = (CardView) objArrX[4];
        k kVar = (k) objArrX[5];
        SwiggyCommonRecyclerView swiggyCommonRecyclerView = (SwiggyCommonRecyclerView) objArrX[3];
        this.w = composeView;
        this.x = dlsIcon;
        this.y = cardView;
        this.z = kVar;
        this.A = swiggyCommonRecyclerView;
        this.E = -1L;
        dlsIcon.setTag(null);
        constraintLayout.setTag(null);
        cardView.setTag(null);
        if (kVar != null) {
            kVar.f10148k = this;
        }
        swiggyCommonRecyclerView.setTag(null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrX[1];
        this.C = appCompatImageView;
        appCompatImageView.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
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
            this.E |= 16;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (ShoppingListV2FragmentViewModel) obj;
        synchronized (this) {
            this.E |= 32;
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
        boolean z;
        boolean z2;
        boolean z3;
        j jVar;
        String str;
        androidx.databinding.q qVar;
        ObservableBoolean observableBoolean;
        HashMap map;
        boolean zG;
        HashMap map2;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        ShoppingListV2FragmentViewModel shoppingListV2FragmentViewModel = this.B;
        if ((126 & j2) != 0) {
            if ((j2 & 96) == 0 || shoppingListV2FragmentViewModel == null) {
                j4 = 128;
                jVar = null;
                str = null;
                map2 = null;
            } else {
                jVar = this.D;
                if (jVar == null) {
                    jVar = new j(1);
                    this.D = jVar;
                }
                jVar.b = shoppingListV2FragmentViewModel;
                j4 = 128;
                str = (String) shoppingListV2FragmentViewModel.A.getF87262a();
                map2 = (HashMap) shoppingListV2FragmentViewModel.N.getF87262a();
            }
            if ((j2 & 100) != 0) {
                j5 = FileUtils.ONE_KB;
                qVar = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.H : null;
                T(2, qVar);
            } else {
                j5 = FileUtils.ONE_KB;
                qVar = null;
            }
            long j6 = j2 & 120;
            j3 = 120;
            if (j6 != 0) {
                ObservableBoolean observableBoolean2 = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.I : null;
                R(3, observableBoolean2);
                z = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != 0) {
                    j2 = z ? j2 | j5 : j2 | 512;
                }
            } else {
                z = false;
            }
            long j7 = j2 & 114;
            if (j7 != 0) {
                observableBoolean = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.F : null;
                R(4, observableBoolean);
                z2 = observableBoolean != null ? observableBoolean.b : false;
                z3 = !z2;
                if (j7 != 0) {
                    j2 = !z2 ? j2 | 256 : j2 | j4;
                }
                map = map2;
            } else {
                z2 = false;
                z3 = false;
                map = map2;
                observableBoolean = null;
            }
        } else {
            j3 = 120;
            j4 = 128;
            j5 = FileUtils.ONE_KB;
            z = false;
            z2 = false;
            z3 = false;
            jVar = null;
            str = null;
            qVar = null;
            observableBoolean = null;
            map = null;
        }
        if ((j2 & j5) != 0) {
            if (shoppingListV2FragmentViewModel != null) {
                observableBoolean = shoppingListV2FragmentViewModel.F;
            }
            R(4, observableBoolean);
            if (observableBoolean != null) {
                z2 = observableBoolean.b;
            }
            z3 = !z2;
            if ((j2 & 114) != 0) {
                j2 = !z2 ? j2 | 256 : j2 | j4;
            }
        }
        long j8 = j2 & j3;
        boolean z4 = (j8 == 0 || !z) ? false : z3;
        if ((j2 & 256) != 0) {
            ObservableField observableField = shoppingListV2FragmentViewModel != null ? shoppingListV2FragmentViewModel.J : null;
            R(1, observableField);
            zG = true ^ z.G(observableField != null ? (Boolean) observableField.e() : null);
        } else {
            zG = false;
        }
        long j9 = j2 & 114;
        if (j9 == 0 || !z3) {
            zG = false;
        }
        if ((j2 & 96) != 0) {
            com.facebook.appevents.c.o0(this.x, jVar);
            this.z.Z(shoppingListV2FragmentViewModel);
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.A, map, true, false, null, null, 0, 0, null, false, null);
            com.google.android.play.core.splitinstall.l.K(this.C, str, BucketKey$BucketKeyValue.PASSIVE);
        }
        if (j8 != 0) {
            com.facebook.appevents.c.z0(this.y, z4);
        }
        if ((j2 & 100) != 0) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.A, qVar);
        }
        if ((j2 & 64) != 0) {
            in.swiggy.android.commonsui.bindingadapters.g.u0(this.A, false);
        }
        if (j9 != 0) {
            com.facebook.appevents.c.z0(this.C, zG);
        }
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 64L;
        }
        this.z.t();
        C();
    }
}
