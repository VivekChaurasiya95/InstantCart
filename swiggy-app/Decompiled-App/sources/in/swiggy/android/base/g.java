package in.swiggy.android.base;

import android.content.Intent;
import android.os.Bundle;
import androidx.databinding.ObservableBoolean;
import androidx.lifecycle.ViewModelKt;
import in.swiggy.android.commons.utils.w;
import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class g extends h {
    public static final /* synthetic */ int C = 0;
    public String B;
    public io.reactivex.disposables.a v = new io.reactivex.disposables.a();
    public final ObservableBoolean w = new ObservableBoolean(false);
    public List x = new ArrayList();
    public boolean y = false;
    public boolean z = false;
    public boolean A = false;

    @Override // in.swiggy.android.mvvm.aarch.a
    public void K3(int i2, int i3, Intent intent) {
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void L3() {
        this.y = true;
        n4();
    }

    @Override // in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public void N3() {
        this.y = false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void O3() {
        this.z = false;
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void P3() {
        this.z = true;
        io.reactivex.disposables.a aVar = this.v;
        if (aVar == null || aVar.b) {
            this.v = new io.reactivex.disposables.a();
        }
        n4();
    }

    @Override // in.swiggy.android.mvvm.aarch.a
    public void Q3() {
    }

    public List h4() {
        return this.x;
    }

    public final String i4() {
        return com.bumptech.glide.d.a0(this.B) ? "" : this.f30504l.d(in.swiggy.android.analytics.b.firebase_page_load_trace, this.B.toLowerCase());
    }

    public void j4() {
        List list = this.x;
        if (list == null || list.isEmpty()) {
            this.x = h4();
        }
    }

    public void k4() {
    }

    public void l4(Bundle bundle) {
    }

    public void m4(Bundle bundle) {
        if (!com.bumptech.glide.d.a0(this.B)) {
            this.s.f(com.bumptech.glide.d.a0(this.B) ? "" : this.f30504l.d(f.firebase_screen_load_trace, this.B.toLowerCase()));
        }
        l4(bundle);
        init();
    }

    public abstract void n4();

    public final void o4(boolean z) {
        if (z) {
            j4();
        } else {
            k4();
        }
        this.w.f(z);
    }

    @Override // in.swiggy.android.base.h, in.swiggy.android.mvvm.aarch.a
    public void onDestroy() {
        io.reactivex.disposables.a aVar = this.v;
        if (aVar != null) {
            aVar.dispose();
        }
        try {
            n.h(ViewModelKt.getViewModelScope(this), null);
            onCleared();
        } catch (Exception e2) {
            w.l("SwiggyBaseViewModel", e2);
        }
    }
}
