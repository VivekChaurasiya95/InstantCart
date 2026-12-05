package in.swiggy.android.commonapp.databinding;

import android.view.View;
import android.webkit.WebView;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;

/* JADX INFO: loaded from: classes4.dex */
public final class v5 extends androidx.databinding.z {
    public final WebView w;
    public in.swiggy.android.discovery.pageviewmodels.m x;
    public long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v5(androidx.databinding.g gVar, View view) {
        super(3, view, gVar);
        WebView webView = (WebView) androidx.databinding.z.x(gVar, view, 1, null, null)[0];
        this.w = webView;
        this.y = -1L;
        webView.setTag(null);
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
                this.y |= 1;
            }
            return true;
        }
        if (i2 == 1) {
            if (i3 != 0) {
                return false;
            }
            synchronized (this) {
                this.y |= 2;
            }
            return true;
        }
        if (i2 != 2) {
            return false;
        }
        if (i3 != 0) {
            return false;
        }
        synchronized (this) {
            this.y |= 4;
        }
        return true;
    }

    @Override // androidx.databinding.z
    public final boolean N(int i2, Object obj) {
        if (225 != i2) {
            return false;
        }
        this.x = (in.swiggy.android.discovery.pageviewmodels.m) obj;
        synchronized (this) {
            this.y |= 8;
        }
        c(225);
        C();
        return true;
    }

    @Override // androidx.databinding.z
    public final void g() {
        long j2;
        boolean z;
        String str;
        boolean z2;
        ObservableBoolean observableBoolean;
        ObservableBoolean observableBoolean2;
        synchronized (this) {
            j2 = this.y;
            this.y = 0L;
        }
        in.swiggy.android.discovery.pageviewmodels.m mVar = this.x;
        long j3 = j2 & 31;
        int i2 = 0;
        ObservableInt observableInt = null;
        if (j3 != 0) {
            if (mVar != null) {
                observableInt = mVar.w;
                observableBoolean = mVar.y;
                observableBoolean2 = mVar.x;
                str = mVar.u;
            } else {
                observableBoolean = null;
                str = null;
                observableBoolean2 = null;
            }
            R(0, observableInt);
            R(1, observableBoolean);
            R(2, observableBoolean2);
            int i3 = observableInt != null ? observableInt.b : 0;
            z = observableBoolean != null ? observableBoolean.b : false;
            int i4 = i3;
            z2 = observableBoolean2 != null ? observableBoolean2.b : false;
            i2 = i4;
        } else {
            z = false;
            str = null;
            z2 = false;
        }
        if (j3 != 0) {
            kotlin.jvm.internal.m.n0(this.w, str, i2, z, z2);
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
            this.y = 16L;
        }
        C();
    }
}
