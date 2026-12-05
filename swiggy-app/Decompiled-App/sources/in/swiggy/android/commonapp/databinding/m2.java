package in.swiggy.android.commonapp.databinding;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.view.SwiggyImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class m2 extends androidx.databinding.z {
    public static final androidx.work.impl.model.z D;
    public in.swiggy.android.discovery.viewmodels.i A;
    public l2 B;
    public long C;
    public final AppCompatImageButton w;
    public final n2 x;
    public final SwiggyImageView y;
    public final u2 z;

    static {
        androidx.work.impl.model.z zVar = new androidx.work.impl.model.z(5);
        D = zVar;
        zVar.Q(0, new String[]{"header_location_selection_home_discovery", "home_header_swiggy_one_entry_point"}, new int[]{3, 4}, new int[]{in.swiggy.android.commonapp.i.header_location_selection_home_discovery, in.swiggy.android.commonapp.i.home_header_swiggy_one_entry_point});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(androidx.databinding.g gVar, View view) {
        super(7, view, gVar);
        Object[] objArrX = androidx.databinding.z.x(gVar, view, 5, D, null);
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) objArrX[1];
        n2 n2Var = (n2) objArrX[3];
        RelativeLayout relativeLayout = (RelativeLayout) objArrX[0];
        SwiggyImageView swiggyImageView = (SwiggyImageView) objArrX[2];
        u2 u2Var = (u2) objArrX[4];
        this.w = appCompatImageButton;
        this.x = n2Var;
        this.y = swiggyImageView;
        this.z = u2Var;
        this.C = -1L;
        appCompatImageButton.setTag(null);
        if (n2Var != null) {
            n2Var.f10148k = this;
        }
        relativeLayout.setTag(null);
        swiggyImageView.setTag(null);
        if (u2Var != null) {
            u2Var.f10148k = this;
        }
        K(view);
        t();
    }

    @Override // androidx.databinding.z
    public final boolean A(int i2, int i3, Object obj) {
        switch (i2) {
            case 0:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i3 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // androidx.databinding.z
    public final void J(LifecycleOwner lifecycleOwner) {
        super.J(lifecycleOwner);
        this.x.J(lifecycleOwner);
        this.z.J(lifecycleOwner);
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        Z((in.swiggy.android.discovery.viewmodels.i) obj);
        return true;
    }

    public final void Z(in.swiggy.android.discovery.viewmodels.i iVar) {
        this.A = iVar;
        synchronized (this) {
            this.C |= 128;
        }
        c(225);
        C();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00a1  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        long j3;
        long j4;
        long j5;
        int i2;
        boolean z;
        String str;
        int iF;
        in.swiggy.android.discovery.viewmodels.f fVar;
        Drawable drawable;
        l2 l2Var;
        Drawable drawable2;
        boolean z2;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        synchronized (this) {
            j2 = this.C;
            this.C = 0L;
        }
        in.swiggy.android.discovery.viewmodels.i iVar = this.A;
        if ((431 & j2) != 0) {
            if ((j2 & 393) != 0) {
                if (iVar != null) {
                    mutableLiveData2 = iVar.c0;
                    mutableLiveData = iVar.a0;
                } else {
                    mutableLiveData = null;
                    mutableLiveData2 = null;
                }
                O(0, mutableLiveData2);
                j4 = 416;
                O(3, mutableLiveData);
                str = mutableLiveData2 != null ? (String) mutableLiveData2.getValue() : null;
                drawable2 = mutableLiveData != null ? (Drawable) mutableLiveData.getValue() : null;
            } else {
                j4 = 416;
                drawable2 = null;
                str = null;
            }
            if ((j2 & 386) != 0) {
                MutableLiveData mutableLiveData3 = iVar != null ? iVar.b0 : null;
                O(1, mutableLiveData3);
                iF = androidx.databinding.z.F(mutableLiveData3 != null ? (Integer) mutableLiveData3.getValue() : null);
            } else {
                iF = 0;
            }
            j5 = 388;
            if ((j2 & 384) == 0 || iVar == null) {
                fVar = null;
                l2Var = null;
            } else {
                fVar = new in.swiggy.android.discovery.viewmodels.f(iVar, 2);
                l2Var = this.B;
                if (l2Var == null) {
                    l2Var = new l2(0);
                    this.B = l2Var;
                }
                l2Var.b = iVar;
            }
            if ((j2 & 388) == 0) {
                z2 = false;
            } else {
                ObservableBoolean observableBoolean = iVar != null ? iVar.e0 : null;
                R(2, observableBoolean);
                if (observableBoolean != null) {
                    z2 = observableBoolean.b;
                } else {
                    z2 = false;
                }
            }
            if ((j2 & j4) != 0) {
                ObservableInt observableInt = iVar != null ? iVar.d0 : null;
                j3 = 384;
                R(5, observableInt);
                if (observableInt != null) {
                    Drawable drawable3 = drawable2;
                    z = z2;
                    i2 = observableInt.b;
                    drawable = drawable3;
                }
            } else {
                j3 = 384;
            }
            drawable = drawable2;
            z = z2;
            i2 = 0;
        } else {
            j3 = 384;
            j4 = 416;
            j5 = 388;
            i2 = 0;
            z = false;
            str = null;
            iF = 0;
            fVar = null;
            drawable = null;
            l2Var = null;
        }
        if ((j2 & j3) != 0) {
            com.facebook.appevents.c.o0(this.w, l2Var);
            this.x.a0(iVar);
            com.facebook.appevents.c.o0(this.z.f10142e, fVar);
            this.z.Z(iVar);
        }
        if ((j2 & j4) != 0) {
            kotlin.jvm.internal.m.d(this.w, i2);
        }
        if ((j2 & 393) != 0) {
            com.google.android.play.core.splitinstall.l.J(this.w, str, drawable, BucketKey$BucketKeyValue.PASSIVE);
        }
        if ((256 & j2) != 0) {
            AppCompatImageButton appCompatImageButton = this.w;
            com.facebook.appevents.c.W(appCompatImageButton, appCompatImageButton.getResources().getString(in.swiggy.android.searchresults.m.action_open), null, null, null, null);
            this.x.Z(Boolean.TRUE);
        }
        if ((j2 & 386) != 0) {
            kotlin.jvm.internal.m.d(this.y, iF);
        }
        if ((j2 & j5) != 0) {
            com.facebook.appevents.c.z0(this.z.f10142e, z);
        }
        this.x.h();
        this.z.h();
    }

    @Override // androidx.databinding.z
    public final boolean p() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.x.p() || this.z.p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.z
    public final void t() {
        synchronized (this) {
            this.C = 256L;
        }
        this.x.t();
        this.z.t();
        C();
    }
}
