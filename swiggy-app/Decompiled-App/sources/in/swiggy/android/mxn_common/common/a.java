package in.swiggy.android.mxn_common.common;

import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.q;
import androidx.databinding.z;
import androidx.recyclerview.widget.RecyclerView;
import in.swiggy.android.commoninterfaces.k;
import in.swiggy.android.mvvm.recyclerview.adapter.b;
import in.swiggy.android.mvvm.recyclerview.adapter.c;
import in.swiggy.android.mxn.grid.nativemxn.u;
import in.swiggy.android.mxn_common.interfaces.d;
import in.swiggy.android.utils.d0;
import java.util.Collection;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends c implements in.swiggy.android.commonsui.recyclerview.adapters.a, d {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public k f60135m;
    public final in.swiggy.android.commonsui.rv.c n;

    public a(HashMap map, Collection collection, in.swiggy.android.commonsui.rv.c cVar) {
        super(map, collection);
        this.f60135m = null;
        this.n = cVar;
    }

    public final void A(k kVar) {
        this.f60135m = kVar;
    }

    @Override // in.swiggy.android.mxn_common.interfaces.d
    public final void a(RecyclerView recyclerView) {
        in.swiggy.android.commonsui.rv.c cVar;
        if (!recyclerView.s || (cVar = this.n) == null) {
            return;
        }
        cVar.f(recyclerView, null);
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.c, androidx.recyclerview.widget.v0
    public final int g(int i2) {
        return super.g(i2 % this.f57895f.size());
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.c, androidx.recyclerview.widget.v0
    /* JADX INFO: renamed from: x */
    public final void n(b bVar, int i2) {
        int size = i2 % this.f57895f.size();
        q qVar = this.f57895f;
        if (qVar == null || qVar.size() <= size) {
            return;
        }
        in.swiggy.android.mvvm.base.a aVar = (in.swiggy.android.mvvm.base.a) this.f57895f.get(size);
        boolean z = aVar instanceof in.swiggy.android.mvvm.c;
        if (z) {
            bVar.K(false);
        }
        if (z) {
            return;
        }
        z zVar = bVar.u;
        zVar.N(((in.swiggy.android.mvvm.recyclerview.adapter.a) this.f57894e.get(aVar.getClass())).f57892a, aVar);
        View view = zVar.f10142e;
        View view2 = zVar.f10142e;
        view.setTag(-124, aVar);
        view2.setTag(-125, Integer.valueOf(size));
        if (i2 == 0 && this.f57895f.size() > 1) {
            view2.post(new in.swiggy.android.imOverlay.ui.b(this, 16));
        }
        if (aVar instanceof in.swiggy.android.commonsui.ui.base.b) {
            in.swiggy.android.commonsui.ui.base.b bVar2 = (in.swiggy.android.commonsui.ui.base.b) aVar;
            if (bVar2.S3() == null) {
                bVar2.init();
                bVar2.R3();
            } else {
                bVar2.T3();
            }
        } else {
            aVar.init();
        }
        if (this.f57897h != null) {
            view2.setOnClickListener(this);
        }
        zVar.j();
        if (aVar instanceof in.swiggy.android.mvvm.interfaces.a) {
            u uVar = (u) ((in.swiggy.android.mvvm.interfaces.a) aVar);
            if (uVar.k1()) {
                in.swiggy.android.utils.q qVar2 = (in.swiggy.android.utils.q) this.f57901l.get(Integer.valueOf(aVar.hashCode()));
                uVar.p1();
                d0.a(zVar, qVar2);
            }
        }
    }

    @Override // in.swiggy.android.mvvm.recyclerview.adapter.c, androidx.recyclerview.widget.v0
    /* JADX INFO: renamed from: y */
    public final b p(int i2, ViewGroup viewGroup) {
        in.swiggy.android.commonsui.rv.c cVar = this.n;
        if (cVar != null) {
            viewGroup.getContext();
            z zVarC = cVar.c(i2, null, false);
            if (zVarC != null) {
                zVarC.J(null);
                return new b(zVarC);
            }
        }
        return super.p(i2, viewGroup);
    }
}
