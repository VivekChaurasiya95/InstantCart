package in.swiggy.android.filters.databinding;

import android.view.View;
import androidx.databinding.z;
import in.swiggy.android.dls.filterchip.dropdown.DropdownChip;
import in.swiggy.android.dls.filterchip.dropdown.k;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends z {
    public final /* synthetic */ int w;
    public in.swiggy.android.view.filtergroup.j x;
    public final DropdownChip y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.z = -1L;
                DropdownChip dropdownChip = (DropdownChip) objArrX[0];
                this.y = dropdownChip;
                dropdownChip.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = z.x(gVar, view, 1, null, null);
                this.z = -1L;
                DropdownChip dropdownChip2 = (DropdownChip) objArrX2[0];
                this.y = dropdownChip2;
                dropdownChip2.setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
        }
        return false;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.view.filtergroup.j) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
            default:
                if (225 != i2) {
                    return false;
                }
                this.x = (in.swiggy.android.view.filtergroup.j) obj;
                synchronized (this) {
                    this.z |= 1;
                    break;
                }
                c(225);
                C();
                return true;
        }
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        k kVar;
        long j3;
        k kVar2;
        String strD = null;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.view.filtergroup.j jVar = this.x;
                long j4 = 3 & j2;
                if (j4 == 0 || jVar == null) {
                    kVar = null;
                } else {
                    k kVar3 = jVar.f68237a;
                    strD = jVar.d();
                    kVar = kVar3;
                }
                if (j4 != 0) {
                    if (z.p >= 4) {
                        this.y.setContentDescription(strD);
                    }
                    this.y.setDataModel(kVar);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.z;
                    this.z = 0L;
                    break;
                }
                in.swiggy.android.view.filtergroup.j jVar2 = this.x;
                long j5 = 3 & j3;
                if (j5 == 0 || jVar2 == null) {
                    kVar2 = null;
                } else {
                    k kVar4 = jVar2.f68237a;
                    strD = jVar2.d();
                    kVar2 = kVar4;
                }
                if (j5 != 0) {
                    if (z.p >= 4) {
                        this.y.setContentDescription(strD);
                    }
                    this.y.setDataModel(kVar2);
                    return;
                }
                return;
        }
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.z != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.z = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
