package in.swiggy.android.imshoppinglist.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.android.dls.button.NormalButton;
import in.swiggy.android.dls.icon.DlsIcon;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z H;
    public static final SparseIntArray I;
    public in.swiggy.android.imshoppinglist.shoppingListV2.search.j A;
    public final DlsIcon B;
    public final View C;
    public final NormalButton D;
    public a E;
    public a F;
    public long G;
    public final CardView w;
    public final androidx.compose.runtime.internal.b x;
    public final LinearLayout y;
    public final q z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(11);
        H = zVar;
        zVar.Q(0, new String[]{"shopping_list_search_query"}, new int[]{6}, new int[]{in.swiggy.android.imshoppinglist.e.shopping_list_search_query});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.info_popup, 2);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.header, 7);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.header_text, 8);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.content_container, 9);
        sparseIntArray.put(in.swiggy.android.imshoppinglist.d.shopping_list_search_frame, 10);
    }

    public b(androidx.databinding.g gVar, View view) {
        Object[] objArrX = z.x(gVar, view, 11, H, I);
        CardView cardView = (CardView) objArrX[4];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[2]);
        LinearLayout linearLayout = (LinearLayout) objArrX[0];
        q qVar = (q) objArrX[6];
        super(2, view, gVar);
        this.w = cardView;
        this.x = bVar;
        this.y = linearLayout;
        this.z = qVar;
        this.G = -1L;
        cardView.setTag(null);
        bVar.f6555e = this;
        DlsIcon dlsIcon = (DlsIcon) objArrX[1];
        this.B = dlsIcon;
        dlsIcon.setTag(null);
        View view2 = (View) objArrX[3];
        this.C = view2;
        view2.setTag(null);
        NormalButton normalButton = (NormalButton) objArrX[5];
        this.D = normalButton;
        normalButton.setTag(null);
        linearLayout.setTag(null);
        if (qVar != null) {
            qVar.f10148k = this;
        }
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
                this.G |= 1;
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
            this.G |= 2;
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
        this.A = (in.swiggy.android.imshoppinglist.shoppingListV2.search.j) obj;
        synchronized (this) {
            this.G |= 4;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.imshoppinglist.shoppingListV2.search.query.g gVarU3;
        a aVar;
        a aVar2;
        synchronized (this) {
            j2 = this.G;
            this.G = 0L;
        }
        in.swiggy.android.imshoppinglist.shoppingListV2.search.j jVar = this.A;
        long j3 = 14 & j2;
        boolean z = false;
        a aVar3 = null;
        if (j3 != 0) {
            int i2 = 1;
            if ((j2 & 12) == 0 || jVar == null) {
                aVar2 = null;
                gVarU3 = null;
                aVar = null;
            } else {
                aVar2 = this.E;
                if (aVar2 == null) {
                    aVar2 = new a(i2);
                    this.E = aVar2;
                }
                aVar2.b = jVar;
                gVarU3 = jVar.U3();
                aVar = this.F;
                if (aVar == null) {
                    aVar = new a(z ? 1 : 0);
                    this.F = aVar;
                }
                aVar.b = jVar;
            }
            ObservableBoolean observableBoolean = jVar != null ? jVar.o : null;
            R(1, observableBoolean);
            z = observableBoolean != null ? observableBoolean.b : false;
            aVar3 = aVar2;
        } else {
            gVarU3 = null;
            aVar = null;
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.w, z);
            com.facebook.appevents.c.z0(this.C, z);
        }
        if ((j2 & 12) != 0) {
            if (this.x.m()) {
                ((z) this.x.b).N(225, jVar);
            }
            com.facebook.appevents.c.o0(this.B, aVar3);
            com.facebook.appevents.c.o0(this.D, aVar);
            this.z.Z(gVarU3);
        }
        this.z.h();
        z zVar = (z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.G != 0) {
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
            this.G = 8L;
        }
        this.z.t();
        C();
    }
}
