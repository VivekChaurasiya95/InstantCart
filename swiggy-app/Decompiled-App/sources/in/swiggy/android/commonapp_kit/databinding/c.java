package in.swiggy.android.commonapp_kit.databinding;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.databinding.g;
import androidx.lifecycle.LifecycleOwner;
import androidx.work.impl.model.z;
import in.swiggy.android.dls.textview.DlsTextView;
import in.swiggy.android.imCart.crouton.h;
import in.swiggy.android.imCart.n0;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends b {
    public static final z F;
    public long E;

    static {
        z zVar = new z(5);
        F = zVar;
        zVar.Q(0, new String[]{"instamart_cart_halfcard_layout", "im_cart_couponless_nudge"}, new int[]{3, 4}, new int[]{n0.instamart_cart_halfcard_layout, in.swiggy.android.commonapp_kit.d.im_cart_couponless_nudge});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(g gVar, View view) {
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, F, null);
        super(gVar, view, (in.swiggy.android.imCart.databinding.c) objArrX[3], (a) objArrX[4], (FrameLayout) objArrX[1], (FrameLayout) objArrX[0], (DlsTextView) objArrX[2]);
        this.E = -1L;
        in.swiggy.android.imCart.databinding.c cVar = this.w;
        if (cVar != null) {
            cVar.f10148k = this;
        }
        a aVar = this.x;
        if (aVar != null) {
            aVar.f10148k = this;
        }
        this.y.setTag(null);
        this.z.setTag(null);
        this.A.setTag(null);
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
                this.E |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i2 != 5) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.w.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (89 == i2) {
            Z((in.swiggy.android.imCart.crouton.f) obj);
            return true;
        }
        if (170 != i2) {
            return false;
        }
        a0((Boolean) obj);
        return true;
    }

    @Override // in.swiggy.android.commonapp_kit.databinding.b
    public final void Z(in.swiggy.android.imCart.crouton.f fVar) {
        this.B = fVar;
        synchronized (this) {
            this.E |= 64;
        }
        c(89);
        C();
    }

    @Override // in.swiggy.android.commonapp_kit.databinding.b
    public final void a0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 128;
        }
        c(170);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0091  */
    /* JADX WARN: Code duplicated, block: B:54:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:72:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:76:0x010d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0114  */
    /* JADX WARN: Code duplicated, block: B:81:0x011f  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        boolean z;
        int i2;
        boolean z2;
        h hVar;
        String str;
        long j5;
        boolean zG;
        View view;
        boolean z3;
        h hVar2;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.E;
            this.E = 0L;
        }
        in.swiggy.android.imCart.crouton.f fVar = this.B;
        Boolean bool = this.C;
        if ((478 & j2) != 0) {
            if ((j2 & 322) != 0) {
                hVar2 = fVar != null ? (h) fVar.q.getF87262a() : null;
                ObservableBoolean observableBoolean = hVar2 != null ? hVar2.f52124i : null;
                j4 = 328;
                R(1, observableBoolean);
                z3 = observableBoolean != null ? observableBoolean.b : false;
            } else {
                j4 = 328;
                z3 = false;
                hVar2 = null;
            }
            if ((j2 & 464) == 0) {
                i2 = 0;
            } else {
                ObservableInt observableInt = fVar != null ? fVar.n : null;
                R(4, observableInt);
                if (observableInt != null) {
                    i2 = observableInt.b;
                } else {
                    i2 = 0;
                }
            }
            if ((j2 & 332) != 0) {
                in.swiggy.android.imCart.crouton.c cVar = fVar != null ? fVar.s : null;
                if ((j2 & 324) != 0) {
                    j3 = 324;
                    ObservableBoolean observableBoolean2 = cVar != null ? cVar.f52048a : null;
                    R(2, observableBoolean2);
                    if (observableBoolean2 != null) {
                        z2 = observableBoolean2.b;
                    }
                    if ((j2 & j4) != 0) {
                        if (cVar != null) {
                            observableField = cVar.b;
                        } else {
                            observableField = null;
                        }
                        R(3, observableField);
                        if (observableField != null) {
                            str = (String) observableField.e();
                            h hVar3 = hVar2;
                            z = z3;
                            hVar = hVar3;
                        }
                        j5 = j2 & 464;
                        if (j5 != 0) {
                            zG = androidx.databinding.z.G(bool);
                        } else {
                            zG = false;
                        }
                        if ((320 & j2) != 0) {
                            this.w.Z(fVar);
                            this.x.Z(hVar);
                        }
                        if ((j2 & 322) != 0) {
                            view = this.x.f10142e;
                            view.getClass();
                            if (!z) {
                                view.clearAnimation();
                                view.setVisibility(8);
                            } else if (view.getVisibility() != 0) {
                                view.setVisibility(0);
                                Animation animationLoadAnimation = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.commonapp_kit.b.slide_from_bottom);
                                animationLoadAnimation.getClass();
                                view.startAnimation(animationLoadAnimation);
                            }
                        }
                        if ((j2 & j3) != 0) {
                            in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z2);
                        }
                        if (j5 != 0) {
                            coil3.svg.internal.a.C(this.z, i2, zG);
                        }
                        if ((j2 & j4) != 0) {
                            com.bumptech.glide.d.y0(this.A, str);
                        }
                        this.w.h();
                        this.x.h();
                    }
                    h hVar4 = hVar2;
                    z = z3;
                    hVar = hVar4;
                } else {
                    j3 = 324;
                }
                z2 = false;
                if ((j2 & j4) != 0) {
                    if (cVar != null) {
                        observableField = cVar.b;
                    } else {
                        observableField = null;
                    }
                    R(3, observableField);
                    if (observableField != null) {
                        str = (String) observableField.e();
                        h hVar5 = hVar2;
                        z = z3;
                        hVar = hVar5;
                    }
                    j5 = j2 & 464;
                    if (j5 != 0) {
                        zG = androidx.databinding.z.G(bool);
                    } else {
                        zG = false;
                    }
                    if ((320 & j2) != 0) {
                        this.w.Z(fVar);
                        this.x.Z(hVar);
                    }
                    if ((j2 & 322) != 0) {
                        view = this.x.f10142e;
                        view.getClass();
                        if (!z) {
                            view.clearAnimation();
                            view.setVisibility(8);
                        } else if (view.getVisibility() != 0) {
                            view.setVisibility(0);
                            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.commonapp_kit.b.slide_from_bottom);
                            animationLoadAnimation2.getClass();
                            view.startAnimation(animationLoadAnimation2);
                        }
                    }
                    if ((j2 & j3) != 0) {
                        in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z2);
                    }
                    if (j5 != 0) {
                        coil3.svg.internal.a.C(this.z, i2, zG);
                    }
                    if ((j2 & j4) != 0) {
                        com.bumptech.glide.d.y0(this.A, str);
                    }
                    this.w.h();
                    this.x.h();
                }
                h hVar6 = hVar2;
                z = z3;
                hVar = hVar6;
            } else {
                j3 = 324;
                h hVar7 = hVar2;
                z = z3;
                hVar = hVar7;
                z2 = false;
            }
        } else {
            j3 = 324;
            j4 = 328;
            z = false;
            i2 = 0;
            z2 = false;
            hVar = null;
        }
        str = null;
        j5 = j2 & 464;
        if (j5 != 0) {
            zG = androidx.databinding.z.G(bool);
        } else {
            zG = false;
        }
        if ((320 & j2) != 0) {
            this.w.Z(fVar);
            this.x.Z(hVar);
        }
        if ((j2 & 322) != 0) {
            view = this.x.f10142e;
            view.getClass();
            if (!z) {
                view.clearAnimation();
                view.setVisibility(8);
            } else if (view.getVisibility() != 0) {
                view.setVisibility(0);
                Animation animationLoadAnimation3 = AnimationUtils.loadAnimation(view.getContext(), in.swiggy.android.commonapp_kit.b.slide_from_bottom);
                animationLoadAnimation3.getClass();
                view.startAnimation(animationLoadAnimation3);
            }
        }
        if ((j2 & j3) != 0) {
            in.swiggy.android.commonapp.bindingadapters.c.m0(this.y, z2);
        }
        if (j5 != 0) {
            coil3.svg.internal.a.C(this.z, i2, zG);
        }
        if ((j2 & j4) != 0) {
            com.bumptech.glide.d.y0(this.A, str);
        }
        this.w.h();
        this.x.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.E != 0) {
                    return true;
                }
                return this.w.p() || this.x.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.E = 256L;
        }
        this.w.t();
        this.x.t();
        C();
    }
}
