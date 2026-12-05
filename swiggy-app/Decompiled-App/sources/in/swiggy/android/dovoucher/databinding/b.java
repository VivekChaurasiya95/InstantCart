package in.swiggy.android.dovoucher.databinding;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.g;
import androidx.databinding.z;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.cardcontainer.CardContainer;
import in.swiggy.android.dls.cardcontainer.h;
import in.swiggy.android.dls.cardcontainer.l;
import in.swiggy.android.dovoucher.viewmodels.p;
import in.swiggy.dls.do_component_kit.vouchercard.ui.DetailHalfCardView;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends z {
    public static final androidx.work.impl.model.z E;
    public final DetailHalfCardView A;
    public in.swiggy.android.doutils.viewmodels.a B;
    public p C;
    public long D;
    public final a w;
    public final ShimmerFrameLayout x;
    public final CardContainer y;
    public final e z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        E = zVar;
        zVar.Q(0, new String[]{"dineout_steal_deal_error_layout"}, new int[]{4}, new int[]{in.swiggy.android.dovoucher.c.dineout_steal_deal_error_layout});
        zVar.Q(2, new String[]{"voucher_card_shimmer"}, new int[]{3}, new int[]{in.swiggy.android.dovoucher.c.voucher_card_shimmer});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(g gVar, View view) {
        super(5, view, gVar);
        Object[] objArrX = z.x(gVar, view, 5, E, null);
        a aVar = (a) objArrX[4];
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX[2];
        CardContainer cardContainer = (CardContainer) objArrX[0];
        e eVar = (e) objArrX[3];
        DetailHalfCardView detailHalfCardView = (DetailHalfCardView) objArrX[1];
        this.w = aVar;
        this.x = shimmerFrameLayout;
        this.y = cardContainer;
        this.z = eVar;
        this.A = detailHalfCardView;
        this.D = -1L;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        shimmerFrameLayout.setTag(null);
        cardContainer.setTag(null);
        if (eVar != null) {
            eVar.f10148k = this;
        }
        detailHalfCardView.setTag(null);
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
        this.z.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            if (56 != i2) {
                return false;
            }
            Z((in.swiggy.android.doutils.viewmodels.a) obj);
            return true;
        }
        this.C = (p) obj;
        synchronized (this) {
            this.D |= 32;
        }
        c(225);
        C();
        return true;
    }

    public final void Z(in.swiggy.android.doutils.viewmodels.a aVar) {
        this.B = aVar;
        synchronized (this) {
            this.D |= 64;
        }
        c(56);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0064  */
    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x006f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007c  */
    /* JADX WARN: Code duplicated, block: B:37:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008c  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        boolean z;
        boolean z2;
        boolean z3;
        in.swiggy.android.dls.cardcontainer.a aVar;
        in.swiggy.android.dls.cardcontainer.a aVar2;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.D;
            this.D = 0L;
        }
        p pVar = this.C;
        in.swiggy.android.doutils.viewmodels.a aVar3 = this.B;
        if ((186 & j2) != 0) {
            if ((j2 & 160) == 0 || pVar == null) {
                aVar2 = null;
            } else {
                aVar2 = new in.swiggy.android.dls.cardcontainer.a(l.b, in.swiggy.android.dls.cardcontainer.f.f44050k, h.f44054a, null, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, false, 56);
            }
            if ((j2 & 162) != 0) {
                ObservableBoolean observableBoolean3 = pVar != null ? pVar.t : null;
                j3 = 0;
                R(1, observableBoolean3);
                if (observableBoolean3 != null) {
                    z2 = observableBoolean3.b;
                }
                if ((j2 & 168) == j3) {
                    z3 = false;
                } else {
                    if (pVar != null) {
                        observableBoolean2 = pVar.u;
                    } else {
                        observableBoolean2 = null;
                    }
                    R(3, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z3 = observableBoolean2.b;
                    } else {
                        z3 = false;
                    }
                }
                if ((j2 & 176) == j3) {
                    z = false;
                } else {
                    if (pVar != null) {
                        observableBoolean = pVar.s;
                    } else {
                        observableBoolean = null;
                    }
                    R(4, observableBoolean);
                    if (observableBoolean != null) {
                        z = observableBoolean.b;
                    } else {
                        z = false;
                    }
                }
                aVar = aVar2;
            } else {
                j3 = 0;
            }
            z2 = false;
            if ((j2 & 168) == j3) {
                z3 = false;
            } else {
                if (pVar != null) {
                    observableBoolean2 = pVar.u;
                } else {
                    observableBoolean2 = null;
                }
                R(3, observableBoolean2);
                if (observableBoolean2 != null) {
                    z3 = observableBoolean2.b;
                } else {
                    z3 = false;
                }
            }
            if ((j2 & 176) == j3) {
                z = false;
            } else {
                if (pVar != null) {
                    observableBoolean = pVar.s;
                } else {
                    observableBoolean = null;
                }
                R(4, observableBoolean);
                if (observableBoolean != null) {
                    z = observableBoolean.b;
                } else {
                    z = false;
                }
            }
            aVar = aVar2;
        } else {
            j3 = 0;
            z = false;
            z2 = false;
            z3 = false;
            aVar = null;
        }
        long j4 = j2 & 192;
        if ((162 & j2) != j3) {
            com.facebook.appevents.c.z0(this.w.f10142e, z2);
        }
        if (j4 != j3) {
            this.w.Z(aVar3);
        }
        if ((176 & j2) != j3) {
            com.facebook.appevents.c.z0(this.x, z);
            in.swiggy.android.discovery.b.S(this.x, z);
        }
        if ((j2 & 160) != j3) {
            this.y.setDataModel(aVar);
        }
        if ((j2 & 168) != j3) {
            com.facebook.appevents.c.z0(this.A, z3);
        }
        this.z.h();
        this.w.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.D != 0) {
                    return true;
                }
                return this.z.p() || this.w.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.D = 128L;
        }
        this.z.t();
        this.w.t();
        C();
    }
}
