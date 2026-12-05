package in.swiggy.android.filters.databinding;

import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.dls.filterchip.active.ActiveChip;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends z {
    public final ActiveChip w;
    public in.swiggy.android.view.filtergroup.e x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(androidx.databinding.g gVar, View view) {
        super(0, view, gVar);
        ActiveChip activeChip = (ActiveChip) z.x(gVar, view, 1, null, null)[0];
        this.w = activeChip;
        this.y = -1L;
        activeChip.setTag(null);
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.view.filtergroup.e) obj;
        synchronized (this) {
            this.y |= 1;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        in.swiggy.android.dls.filterchip.active.c cVar;
        Function0 function0;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.view.filtergroup.e eVar = this.x;
        long j3 = j2 & 3;
        String str = null;
        if (j3 != 0) {
            if (eVar != null) {
                cVar = eVar.f68217a;
                function0 = eVar.f68219d;
            } else {
                cVar = null;
                function0 = null;
            }
            if (cVar != null) {
                str = cVar.f45032a;
            }
        } else {
            cVar = null;
            function0 = null;
        }
        if (j3 != 0) {
            if (z.p >= 4) {
                this.w.setContentDescription(str);
            }
            com.facebook.appevents.c.o0(this.w, function0);
            this.w.setDataModel(cVar);
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.y = 2L;
        }
        C();
    }
}
