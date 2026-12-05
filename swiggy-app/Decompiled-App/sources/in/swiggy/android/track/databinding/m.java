package in.swiggy.android.track.databinding;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableField;
import androidx.lifecycle.LifecycleOwner;
import in.swiggy.dls.componentkit.ads.ui.NativeAdsView;
import in.swiggy.dls.componentkit.databinding.c1;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes7.dex */
public final class m extends androidx.databinding.z {
    public static final androidx.work.impl.model.z B;
    public long A;
    public final NativeAdsView w;
    public final ImageView x;
    public final n y;
    public in.swiggy.android.track.v4.viewmodels.immersiveads.a z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(4);
        B = zVar;
        zVar.Q(0, new String[]{"item_track_image_ads_layout"}, new int[]{3}, new int[]{in.swiggy.android.track.k.item_track_image_ads_layout});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(androidx.databinding.g gVar, View view) {
        super(6, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 4, B, null);
        NativeAdsView nativeAdsView = (NativeAdsView) objArrX[1];
        ImageView imageView = (ImageView) objArrX[2];
        n nVar = (n) objArrX[3];
        this.w = nativeAdsView;
        this.x = imageView;
        this.y = nVar;
        this.A = -1L;
        nativeAdsView.setTag(null);
        imageView.setTag(null);
        ((FrameLayout) objArrX[0]).setTag(null);
        if (nVar != null) {
            nVar.f10148k = this;
        }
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
                this.A |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 2;
            }
            return true;
        }
        if (i2 == 2) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 4;
            }
            return true;
        }
        if (i2 == 3) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 8;
            }
            return true;
        }
        if (i2 == 4) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.A |= 16;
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
            this.A |= 32;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.y.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.z = (in.swiggy.android.track.v4.viewmodels.immersiveads.a) obj;
        synchronized (this) {
            this.A |= 64;
        }
        c(225);
        C();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083 A[PHI: r2
  0x0083: PHI (r2v5 long) = (r2v0 long), (r2v11 long) binds: [B:29:0x005f, B:42:0x007d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:80:0x00de  */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        in.swiggy.android.track.v4.viewmodels.immersiveads.d dVar;
        int i2;
        int iF;
        int i3;
        in.swiggy.dls.componentkit.ads.ui.a aVar;
        Float f2;
        in.swiggy.dls.componentkit.ads.ui.a aVar2;
        int i4;
        int i5;
        ObservableField observableField;
        synchronized (this) {
            j2 = this.A;
            this.A = 0L;
        }
        in.swiggy.android.track.v4.viewmodels.immersiveads.a aVar3 = this.z;
        if ((253 & j2) != 0) {
            if ((j2 & 193) == 0) {
                aVar2 = null;
            } else {
                ObservableField observableField2 = aVar3 != null ? aVar3.u : null;
                R(0, observableField2);
                if (observableField2 != null) {
                    aVar2 = (in.swiggy.dls.componentkit.ads.ui.a) observableField2.e();
                } else {
                    aVar2 = null;
                }
            }
            if ((j2 & 196) != 0) {
                ObservableField observableField3 = aVar3 != null ? aVar3.f67546m : null;
                R(2, observableField3);
                iF = androidx.databinding.z.F(observableField3 != null ? (Integer) observableField3.e() : null);
            } else {
                iF = 0;
            }
            long j5 = j2 & 200;
            j3 = 192;
            if (j5 == 0) {
                i4 = 0;
            } else {
                ObservableBoolean observableBoolean = aVar3 != null ? aVar3.t : null;
                R(3, observableBoolean);
                boolean z = observableBoolean != null ? observableBoolean.b : false;
                if (j5 != 0) {
                    j2 |= z ? 512L : 256L;
                }
                if (z) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
            }
            long j6 = j2 & 208;
            if (j6 != 0) {
                ObservableBoolean observableBoolean2 = aVar3 != null ? aVar3.s : null;
                j4 = 224;
                R(4, observableBoolean2);
                boolean z2 = observableBoolean2 != null ? observableBoolean2.b : false;
                if (j6 != 0) {
                    j2 |= z2 ? 2048L : FileUtils.ONE_KB;
                }
                if (!z2) {
                    i5 = 8;
                }
                if ((j2 & j4) == 0) {
                    f2 = null;
                } else {
                    if (aVar3 != null) {
                        observableField = aVar3.r;
                    } else {
                        observableField = null;
                    }
                    R(5, observableField);
                    if (observableField != null) {
                        f2 = (Float) observableField.e();
                    } else {
                        f2 = null;
                    }
                }
                if ((j2 & 192) != 0 || aVar3 == null) {
                    i2 = i4;
                    dVar = null;
                } else {
                    dVar = aVar3.o;
                    i2 = i4;
                }
                aVar = aVar2;
                i3 = i5;
            } else {
                j4 = 224;
            }
            i5 = 0;
            if ((j2 & j4) == 0) {
                f2 = null;
            } else {
                if (aVar3 != null) {
                    observableField = aVar3.r;
                } else {
                    observableField = null;
                }
                R(5, observableField);
                if (observableField != null) {
                    f2 = (Float) observableField.e();
                } else {
                    f2 = null;
                }
            }
            if ((j2 & 192) != 0) {
                i2 = i4;
                dVar = null;
            } else {
                i2 = i4;
                dVar = null;
            }
            aVar = aVar2;
            i3 = i5;
        } else {
            j3 = 192;
            j4 = 224;
            dVar = null;
            i2 = 0;
            iF = 0;
            i3 = 0;
            aVar = null;
            f2 = null;
        }
        if ((j2 & 200) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
            kotlin.jvm.internal.m.d(this.x, i2);
        }
        if ((j2 & 193) != 0) {
            this.w.setDataModel(aVar);
        }
        if ((j2 & j4) != 0) {
            NativeAdsView nativeAdsView = this.w;
            nativeAdsView.getClass();
            c1 c1Var = nativeAdsView.b;
            ViewGroup.LayoutParams layoutParams = c1Var.b.getLayoutParams();
            androidx.constraintlayout.widget.e eVar = layoutParams instanceof androidx.constraintlayout.widget.e ? (androidx.constraintlayout.widget.e) layoutParams : null;
            if (eVar != null) {
                if (f2 != null) {
                    ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = (int) f2.floatValue();
                }
                c1Var.b.setLayoutParams(eVar);
            }
        }
        if ((j2 & 196) != 0) {
            com.facebook.appevents.c.k0(this.x, iF);
        }
        if ((j2 & 208) != 0) {
            kotlin.jvm.internal.m.d(this.y.f10142e, i3);
        }
        if ((j2 & j3) != 0) {
            this.y.Z(dVar);
        }
        this.y.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.A != 0) {
                    return true;
                }
                return this.y.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.A = 128L;
        }
        this.y.t();
        C();
    }
}
