package in.swiggy.android.imPdp.viewmodels;

import androidx.databinding.ObservableBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class m0 extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52914d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f52915e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52916f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.compose.foundation.pager.h0 f52917g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52918h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableBoolean f52919i;

    public m0(String str, int i2, boolean z, androidx.compose.foundation.pager.h0 h0Var) {
        this.f52914d = str;
        this.f52915e = i2;
        this.f52916f = z;
        this.f52917g = h0Var;
        this.f52918h = i2 == 0;
        this.f52919i = new ObservableBoolean(i2 == 0);
    }
}
