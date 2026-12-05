package in.swiggy.android.web.intentChooser;

import androidx.databinding.ObservableArrayList;
import in.swiggy.android.mxn.grid.nativemxn.m;
import in.swiggy.android.track.v4.service.a0;
import in.swiggy.android.web.i;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.mvvm.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.web.utility.c f68558a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f68559c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ObservableArrayList f68560d = new ObservableArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f68561e = LazyKt.lazy(new a0(10));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f68562f = new m(this, 3);

    public c(in.swiggy.android.web.utility.c cVar, a aVar, i iVar) {
        this.f68558a = cVar;
        this.b = aVar;
        this.f68559c = iVar;
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.web.utility.c.e(this.f68558a, null, this.f68560d, 1);
    }
}
