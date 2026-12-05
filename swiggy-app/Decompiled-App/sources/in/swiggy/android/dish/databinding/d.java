package in.swiggy.android.dish.databinding;

import android.text.Spanned;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.dls.addbutton.AddItemButtonV2;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.tejas.commons.feature.listing.dish.model.ListingMenuItem;
import in.swiggy.android.tejas.commons.oldapi.models.menu.MenuItem;
import java.util.HashMap;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends androidx.databinding.z {
    public static final SparseIntArray E;
    public final View A;
    public in.swiggy.android.dish.customisation.viewmodels.l B;
    public final ConstraintLayout C;
    public long D;
    public final AddItemButtonV2 w;
    public final androidx.compose.runtime.internal.b x;
    public final RecyclerView y;
    public final DlsTextView z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(in.swiggy.android.dish.g.final_price, 3);
        sparseIntArray.put(in.swiggy.android.dish.g.shadow, 5);
    }

    public d(androidx.databinding.g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 6, null, E);
        AddItemButtonV2 addItemButtonV2 = (AddItemButtonV2) objArrX[4];
        androidx.compose.runtime.internal.b bVar = new androidx.compose.runtime.internal.b((ViewStub) objArrX[3]);
        RecyclerView recyclerView = (RecyclerView) objArrX[1];
        DlsTextView dlsTextView = (DlsTextView) objArrX[2];
        View view2 = (View) objArrX[5];
        super(3, view, gVar);
        this.w = addItemButtonV2;
        this.x = bVar;
        this.y = recyclerView;
        this.z = dlsTextView;
        this.A = view2;
        this.D = -1L;
        addItemButtonV2.setTag(null);
        bVar.f6555e = this;
        recyclerView.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrX[0];
        this.C = constraintLayout;
        constraintLayout.setTag(null);
        dlsTextView.setTag(null);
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
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.D |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.B = (in.swiggy.android.dish.customisation.viewmodels.l) obj;
        synchronized (this) {
            this.D |= 8;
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
        int i2;
        boolean z;
        Spanned spanned;
        String string;
        in.swiggy.android.dls.addbutton.g gVar;
        String str;
        androidx.databinding.q qVar;
        boolean z2;
        boolean z3;
        boolean z4;
        MenuItem menuItem;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        in.swiggy.android.dish.customisation.viewmodels.l lVar = this.B;
        long j6 = 31 & j2;
        boolean z5 = false;
        i = 0;
        int i3 = 0;
        float dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j6 != 0) {
            long j7 = j2 & 24;
            j3 = 0;
            if (j7 != 0) {
                if (lVar != null) {
                    gVar = (in.swiggy.android.dls.addbutton.g) lVar.q.getF87262a();
                    j4 = 28;
                    str = lVar.o;
                    z4 = lVar.f43472h;
                    j5 = 26;
                    ListingMenuItem listingMenuItem = (ListingMenuItem) CollectionsKt.firstOrNull(lVar.f43468d.getItem().getItems());
                    z3 = (listingMenuItem == null || (menuItem = listingMenuItem.getMenuItem()) == null || !menuItem.mIsMealItem) ? false : true;
                } else {
                    j4 = 28;
                    j5 = 26;
                    z4 = false;
                    z3 = false;
                    gVar = null;
                    str = null;
                }
                if (j7 != 0) {
                    j2 |= z4 ? 64L : 32L;
                }
                dimension = this.C.getResources().getDimension(z4 ? in.swiggy.android.dls.h.spacing_large : in.swiggy.android.dls.h.spacing_medium);
                z2 = !z3;
            } else {
                j4 = 28;
                j5 = 26;
                z2 = false;
                z3 = false;
                gVar = null;
                str = null;
            }
            if ((j2 & 25) != 0) {
                ObservableInt observableInt = lVar != null ? lVar.f43477m : null;
                R(0, observableInt);
                if (observableInt != null) {
                    i3 = observableInt.b;
                }
            }
            if ((j2 & j5) != 0) {
                qVar = lVar != null ? lVar.f43476l : null;
                T(1, qVar);
            } else {
                qVar = null;
            }
            if ((j2 & j4) != 0) {
                ObservableField observableField = lVar != null ? lVar.n : null;
                R(2, observableField);
                spanned = observableField != null ? (Spanned) observableField.e() : null;
                if (spanned != null) {
                    string = spanned.toString();
                    boolean z6 = z3;
                    z = z2;
                    i2 = i3;
                    z5 = z6;
                } else {
                    boolean z7 = z3;
                    z = z2;
                    i2 = i3;
                    z5 = z7;
                    string = null;
                }
            } else {
                boolean z8 = z3;
                z = z2;
                i2 = i3;
                z5 = z8;
                spanned = null;
                string = null;
            }
        } else {
            j3 = 0;
            j4 = 28;
            j5 = 26;
            i2 = 0;
            z = false;
            spanned = null;
            string = null;
            gVar = null;
            str = null;
            qVar = null;
        }
        float f2 = dimension;
        long j8 = j2 & 16;
        HashMap map = j8 != j3 ? (HashMap) in.swiggy.android.dish.viewprovider.a.f43854g.getF87262a() : null;
        if ((24 & j2) != j3) {
            this.w.setDataModel(gVar);
            if (!this.x.m()) {
                com.facebook.appevents.c.z0((ViewStub) this.x.f6552a, z5);
            }
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(61, str);
            }
            kotlin.jvm.internal.m.e0(this.C, f2);
            com.facebook.appevents.c.z0(this.z, z);
        }
        if ((j2 & 25) != j3) {
            in.swiggy.android.widget.grid.rxcards.view.di.b.v0(this.w, i2);
        }
        if ((j2 & j4) != j3) {
            if (this.x.m()) {
                ((androidx.databinding.z) this.x.b).N(60, string);
            }
            com.bumptech.glide.d.y0(this.z, spanned);
        }
        if ((j2 & j5) != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.M0(this.y, qVar);
        }
        if (j8 != j3) {
            in.swiggy.android.mvvm.bindingadapters.b.K0(this.y, map, true, false, null, null, 0, 0, null, false, null);
        }
        androidx.databinding.z zVar = (androidx.databinding.z) this.x.b;
        if (zVar != null) {
            zVar.h();
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 16L;
        }
        C();
    }
}
