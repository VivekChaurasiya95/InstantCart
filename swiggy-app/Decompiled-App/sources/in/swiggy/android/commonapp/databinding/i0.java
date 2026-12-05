package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.facebook.shimmer.ShimmerFrameLayout;
import in.swiggy.android.dls.DLSLottieAnimationView;
import in.swiggy.android.dls.filterchip.button.ButtonChip;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.instamart_widgets.view.PerforationDividerView;
import in.swiggy.dls.componentkit.menuitem.HorizontalMenuItemCompact;

/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends androidx.databinding.z {
    public final /* synthetic */ int w;
    public long x;
    public final View y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(androidx.databinding.g gVar, View view, int i2) {
        super(0, view, gVar);
        this.w = i2;
        switch (i2) {
            case 1:
                Object[] objArrX = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(1, view, gVar);
                this.x = -1L;
                DlsTextView dlsTextView = (DlsTextView) objArrX[0];
                this.y = dlsTextView;
                dlsTextView.setTag(null);
                K(view);
                t();
                break;
            case 2:
                Object[] objArrX2 = androidx.databinding.z.x(gVar, view, 1, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ButtonChip buttonChip = (ButtonChip) objArrX2[0];
                this.y = buttonChip;
                buttonChip.setTag(null);
                K(view);
                t();
                break;
            case 3:
                PerforationDividerView perforationDividerView = (PerforationDividerView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
                super(0, view, gVar);
                this.y = perforationDividerView;
                this.x = -1L;
                perforationDividerView.setTag(null);
                K(view);
                t();
                break;
            case 4:
                Object[] objArrX3 = androidx.databinding.z.x(gVar, view, 2, null, null);
                HorizontalMenuItemCompact horizontalMenuItemCompact = (HorizontalMenuItemCompact) objArrX3[1];
                LinearLayout linearLayout = (LinearLayout) objArrX3[0];
                super(1, view, gVar);
                this.y = horizontalMenuItemCompact;
                this.x = -1L;
                horizontalMenuItemCompact.setTag(null);
                linearLayout.setTag(null);
                K(view);
                t();
                break;
            case 5:
                Object[] objArrX4 = androidx.databinding.z.x(gVar, view, 2, null, null);
                super(0, view, gVar);
                this.x = -1L;
                ((LinearLayout) objArrX4[0]).setTag(null);
                ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) objArrX4[1];
                this.y = shimmerFrameLayout;
                shimmerFrameLayout.setTag(null);
                K(view);
                t();
                break;
            default:
                Object[] objArrX5 = androidx.databinding.z.x(gVar, view, 2, null, null);
                DLSLottieAnimationView dLSLottieAnimationView = (DLSLottieAnimationView) objArrX5[1];
                this.y = dLSLottieAnimationView;
                this.x = -1L;
                dLSLottieAnimationView.setTag(null);
                ((FrameLayout) objArrX5[0]).setTag(null);
                K(view);
                t();
                break;
        }
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (this.w) {
            case 0:
                return false;
            case 1:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            case 2:
                return false;
            case 3:
                return false;
            case 4:
                if (i2 == 0) {
                    if (i3 == 0) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        switch (this.w) {
            case 0:
                return true;
            case 1:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.x |= 2;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 2:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.x |= 1;
                            break;
                        }
                        c(225);
                        C();
                        return true;
                    }
                    defpackage.e.c();
                }
                return false;
            case 3:
                if (225 != i2) {
                    return false;
                }
                return true;
            case 4:
                if (225 == i2) {
                    if (obj == null) {
                        synchronized (this) {
                            this.x |= 2;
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
                if (225 != i2) {
                    return false;
                }
                return true;
        }
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        switch (this.w) {
            case 0:
                synchronized (this) {
                    j2 = this.x;
                    this.x = 0L;
                    break;
                }
                if ((j2 & 1) != 0) {
                    in.swiggy.android.commonsui.bindingadapters.u.v((DLSLottieAnimationView) this.y, null, 0, 0, null, null, null, null, null, null, null, Boolean.FALSE);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j3 = this.x;
                    this.x = 0L;
                    break;
                }
                long j8 = j3 & 7;
                if (j8 != 0) {
                    R(0, null);
                }
                if (j8 != 0) {
                    com.bumptech.glide.d.y0((DlsTextView) this.y, null);
                    return;
                }
                return;
            case 2:
                synchronized (this) {
                    j4 = this.x;
                    this.x = 0L;
                    break;
                }
                if ((j4 & 3) != 0) {
                    com.facebook.appevents.c.o0((ButtonChip) this.y, null);
                    ((ButtonChip) this.y).setDataModel((in.swiggy.android.dls.filterchip.button.a) null);
                    return;
                }
                return;
            case 3:
                synchronized (this) {
                    j5 = this.x;
                    this.x = 0L;
                    break;
                }
                if ((j5 & 2) != 0) {
                    PerforationDividerView perforationDividerView = (PerforationDividerView) this.y;
                    perforationDividerView.setBarColor(androidx.databinding.z.n(perforationDividerView, in.swiggy.android.instamart_widgets.b.price_lock_tnc_divider));
                    return;
                }
                return;
            case 4:
                synchronized (this) {
                    j6 = this.x;
                    this.x = 0L;
                    break;
                }
                long j9 = j6 & 7;
                if (j9 != 0) {
                    R(0, null);
                }
                if (j9 != 0) {
                    ((HorizontalMenuItemCompact) this.y).setQuantity(0);
                }
                if ((6 & j6) != 0) {
                    ((HorizontalMenuItemCompact) this.y).setDataModel((in.swiggy.dls.componentkit.menuitem.j) null);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j7 = this.x;
                    this.x = 0L;
                    break;
                }
                if ((j7 & 2) != 0) {
                    in.swiggy.android.dodigitalmenu.bindings.d.c((ShimmerFrameLayout) this.y, Boolean.TRUE);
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
                        return this.x != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 2:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            case 3:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
            case 4:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th5) {
                        throw th5;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.x != 0;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        switch (this.w) {
            case 0:
                synchronized (this) {
                    this.x = 1L;
                    break;
                }
                C();
                return;
            case 1:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            case 2:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 3:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
            case 4:
                synchronized (this) {
                    this.x = 4L;
                    break;
                }
                C();
                return;
            default:
                synchronized (this) {
                    this.x = 2L;
                    break;
                }
                C();
                return;
        }
    }
}
