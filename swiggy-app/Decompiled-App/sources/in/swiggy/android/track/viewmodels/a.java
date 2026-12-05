package in.swiggy.android.track.viewmodels;

import android.graphics.Color;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commonsui.ui.f;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.track.i;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public k f67834d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObservableInt f67835e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ObservableInt f67836f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ObservableInt f67837g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f67838h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f67839i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f67840j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f67841k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f67842l;

    public a(int i2, k kVar) {
        kVar.getClass();
        this.f67835e = new ObservableInt(0);
        this.f67836f = new ObservableInt(-2);
        int i3 = i.rectangle_transparent;
        this.f67837g = new ObservableInt(i3);
        this.f67838h = i3;
        this.f67839i = f.transparent;
        this.f67840j = "";
        this.f67842l = true;
        this.f67841k = i2;
        this.f67834d = kVar;
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        String str = this.f67840j;
        k kVar = this.f67834d;
        if (kVar != null) {
            boolean z = this.f67842l;
            ObservableInt observableInt = this.f67836f;
            if (z) {
                observableInt.f(kVar.n(this.f67841k));
            } else {
                observableInt.f(0);
            }
            int length = str.length();
            ObservableInt observableInt2 = this.f67835e;
            if (length > 0) {
                observableInt2.f(Color.parseColor(str));
            } else {
                observableInt2.f(kVar.a(this.f67839i));
            }
            int i2 = this.f67838h;
            if (i2 != 0) {
                this.f67837g.f(i2);
            }
        }
    }
}
