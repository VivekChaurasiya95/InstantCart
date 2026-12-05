package in.swiggy.android.mxn.grid.nativemxn;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class w extends u {
    @Override // in.swiggy.android.mxn.grid.nativemxn.u
    public final void A1(RecyclerView recyclerView) {
        recyclerView.getClass();
    }

    public final void B1() {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(this.I);
        if (aVar == null || !(aVar instanceof in.swiggy.android.widget.commons.d)) {
            return;
        }
        this.f4.a(0, aVar);
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.u, in.swiggy.android.mxn.grid.helpers.h
    public final void M(in.swiggy.android.mxn.grid.helpers.b bVar) {
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.u, in.swiggy.android.listingkit.interfaces.g
    public final void a() {
        super.a();
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(this.I);
        in.swiggy.android.listingkit.interfaces.u uVar = aVar instanceof in.swiggy.android.listingkit.interfaces.u ? (in.swiggy.android.listingkit.interfaces.u) aVar : null;
        if (uVar != null) {
            uVar.C1(true);
        }
        in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
        if (gVar != null) {
            gVar.e(100);
        }
        x1(0, false);
    }

    @Override // in.swiggy.android.mxn.grid.nativemxn.u, in.swiggy.android.listingkit.interfaces.g
    public final void c() {
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) CollectionsKt.firstOrNull(this.I);
        in.swiggy.android.listingkit.interfaces.u uVar = aVar instanceof in.swiggy.android.listingkit.interfaces.u ? (in.swiggy.android.listingkit.interfaces.u) aVar : null;
        if (uVar != null) {
            uVar.C1(false);
        }
        in.swiggy.android.listingkit.interfaces.g gVar = aVar instanceof in.swiggy.android.listingkit.interfaces.g ? (in.swiggy.android.listingkit.interfaces.g) aVar : null;
        if (gVar != null) {
            gVar.e(0);
        }
        super.c();
    }
}
