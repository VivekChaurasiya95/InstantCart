package in.swiggy.android.feature.rating.viewmodel;

import androidx.databinding.ObservableBoolean;
import in.swiggy.android.dls.filterchip.inline.UIType;
import in.swiggy.android.dls.filterchip.inline.p;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f50008a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f50009c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f50010d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ObservableBoolean f50011e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p f50012f;

    public c(String str, String str2, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar, a aVar, a aVar2) {
        iVar.getClass();
        jVar.getClass();
        this.f50008a = str;
        this.b = str2;
        this.f50009c = aVar;
        this.f50010d = aVar2;
        this.f50011e = new ObservableBoolean(false);
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        this.f50012f = new p(new in.swiggy.android.dls.filterchip.inline.a(this.b), (String) null, (UIType) null, new DispositionItemViewModel$init$1(1, this, c.class, "onStateChangeListener", "onStateChangeListener(Z)V", 0), 10);
    }
}
