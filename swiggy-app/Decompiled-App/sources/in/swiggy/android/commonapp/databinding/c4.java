package in.swiggy.android.commonapp.databinding;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import in.swiggy.dls.componentkit.searchbar.SearchBarItem;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes4.dex */
public final class c4 extends androidx.databinding.z {
    public final SearchBarItem w;
    public in.swiggy.android.discovery.g x;
    public Boolean y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c4(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 2, null, null);
        SearchBarItem searchBarItem = (SearchBarItem) objArrX[1];
        this.w = searchBarItem;
        this.z = -1L;
        ((FrameLayout) objArrX[0]).setTag(null);
        searchBarItem.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (196 == i2) {
            Z((Boolean) obj);
            return true;
        }
        if (225 != i2) {
            return false;
        }
        a0((in.swiggy.android.discovery.g) obj);
        return true;
    }

    public final void Z(Boolean bool) {
        this.y = bool;
        synchronized (this) {
            this.z |= 1;
        }
        c(196);
        C();
    }

    public final void a0(in.swiggy.android.discovery.g gVar) {
        this.x = gVar;
        synchronized (this) {
            this.z |= 2;
        }
        c(225);
        C();
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float dimension;
        in.swiggy.dls.componentkit.searchbar.a aVar;
        Function0 function0;
        Resources resources;
        int i2;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        Boolean bool = this.y;
        in.swiggy.android.discovery.g gVar = this.x;
        long j3 = j2 & 5;
        if (j3 != 0) {
            boolean zG = androidx.databinding.z.G(bool);
            if (j3 != 0) {
                j2 |= zG ? 16L : 8L;
            }
            SearchBarItem searchBarItem = this.w;
            if (zG) {
                resources = searchBarItem.getResources();
                i2 = in.swiggy.android.commonsui.ui.g.dimen_12dp;
            } else {
                resources = searchBarItem.getResources();
                i2 = in.swiggy.android.commonapp.f.dimen_0dp;
            }
            dimension = resources.getDimension(i2);
        } else {
            dimension = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        }
        long j4 = 6 & j2;
        if (j4 == 0 || gVar == null) {
            aVar = null;
            function0 = null;
        } else {
            aVar = gVar.f41948a;
            function0 = gVar.b;
        }
        if ((j2 & 5) != 0) {
            kotlin.jvm.internal.m.j0(this.w, dimension);
        }
        if (j4 != 0) {
            com.facebook.appevents.c.o0(this.w, function0);
            SearchBarItem searchBarItem2 = this.w;
            searchBarItem2.getClass();
            aVar.getClass();
            searchBarItem2.setDataModel(aVar);
            searchBarItem2.q(true);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.z = 4L;
        }
        C();
    }
}
