package in.swiggy.android.foodcommons.databinding;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.z;
import in.swiggy.matchhours.ui.MatchHourFloatyView;
import kotlin.jvm.internal.m;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends z {
    public in.swiggy.matchhours.ui.margin.a w;
    public boolean x;
    public final MatchHourFloatyView y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(androidx.databinding.g gVar, View view) {
        super(2, view, gVar);
        Object[] objArrX = z.x(gVar, view, 1, null, null);
        this.z = -1L;
        MatchHourFloatyView matchHourFloatyView = (MatchHourFloatyView) objArrX[0];
        this.y = matchHourFloatyView;
        matchHourFloatyView.setTag(null);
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
                this.z |= 1;
            }
            return true;
        }
        if (i2 != 1) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 2;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (96 == i2) {
            this.x = ((Boolean) obj).booleanValue();
            synchronized (this) {
                this.z |= 4;
            }
            c(96);
            C();
            return true;
        }
        if (63 != i2) {
            return false;
        }
        this.w = (in.swiggy.matchhours.ui.margin.a) obj;
        synchronized (this) {
            this.z |= 8;
        }
        c(63);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        float fD;
        synchronized (this) {
            j2 = this.z;
            this.z = 0L;
        }
        boolean z = this.x;
        in.swiggy.matchhours.ui.margin.a aVar = this.w;
        long j3 = 20 & j2;
        long j4 = 27 & j2;
        float fD2 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
        if (j4 != 0) {
            if ((j2 & 25) != 0) {
                ObservableField observableFieldB = aVar != null ? aVar.b() : null;
                R(0, observableFieldB);
                fD = z.D(observableFieldB != null ? (Float) observableFieldB.e() : null);
            } else {
                fD = 0.0f;
            }
            if ((j2 & 26) != 0) {
                ObservableField observableFieldA = aVar != null ? aVar.a() : null;
                R(1, observableFieldA);
                fD2 = z.D(observableFieldA != null ? (Float) observableFieldA.e() : null);
            }
        } else {
            fD = 0.0f;
        }
        if ((26 & j2) != 0) {
            m.e0(this.y, fD2);
        }
        if ((j2 & 25) != 0 && z.p >= 11) {
            this.y.setTranslationY(fD);
        }
        if (j3 != 0) {
            com.facebook.appevents.c.z0(this.y, z);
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
            this.z = 16L;
        }
        C();
    }
}
