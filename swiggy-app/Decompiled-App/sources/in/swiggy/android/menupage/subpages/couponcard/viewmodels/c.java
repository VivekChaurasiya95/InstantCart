package in.swiggy.android.menupage.subpages.couponcard.viewmodels;

import androidx.databinding.ObservableField;
import in.swiggy.android.base.h;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends h {
    public final ObservableField v;
    public final String w;

    public c(String str) {
        str.getClass();
        this.v = new ObservableField("");
        this.w = str;
    }

    @Override // in.swiggy.android.commonsui.ui.base.b
    public final void T3() {
        this.v.f(this.w);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        this.v.f(this.w);
    }
}
