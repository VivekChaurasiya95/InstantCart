package in.swiggy.android.dash.databinding;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import in.swiggy.android.dls.textview.DlsTextView;

/* JADX INFO: loaded from: classes3.dex */
public final class i1 extends androidx.databinding.z {
    public final /* synthetic */ int w;
    public final DlsTextView x;
    public final DlsTextView y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView = (DlsTextView) objArrX[1];
                DlsTextView dlsTextView2 = (DlsTextView) objArrX[2];
                super(0, view, gVar);
                this.x = dlsTextView;
                this.y = dlsTextView2;
                this.z = -1L;
                dlsTextView.setTag(null);
                ((ConstraintLayout) objArrX[0]).setTag(null);
                dlsTextView2.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 3, null, null);
                DlsTextView dlsTextView3 = (DlsTextView) objArrX2[2];
                DlsTextView dlsTextView4 = (DlsTextView) objArrX2[1];
                this.x = dlsTextView3;
                this.y = dlsTextView4;
                this.z = -1L;
                dlsTextView3.setTag(null);
                dlsTextView4.setTag(null);
                ((ConstraintLayout) objArrX2[0]).setTag(null);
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
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            default:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.z |= 1;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.z;
                    this.z = 0L;
                    break;
                }
                if ((j2 & 3) != 0) {
                    com.bumptech.glide.d.y0(this.x, null);
                    com.bumptech.glide.d.y0(this.y, null);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.z;
                    this.z = 0L;
                    break;
                }
                if ((j3 & 3) != 0) {
                    in.swiggy.android.network.interceptors.v.E(this.x, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    in.swiggy.android.network.interceptors.v.B(this.x, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                    com.bumptech.glide.d.y0(this.y, null);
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
