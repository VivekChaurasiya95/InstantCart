package in.swiggy.android.track.addressUpdate.handlers;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.mvvm.services.k;
import kotlin.Lazy;
import kotlin.LazyKt;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k f66184d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f66185e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f66186f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MutableLiveData f66187g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f66188h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f66189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Lazy f66190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Lazy f66191k;

    public b(in.swiggy.android.commons.utils.contextservice.c cVar, k kVar, in.swiggy.android.commons.utils.a aVar) {
        cVar.getClass();
        kVar.getClass();
        aVar.getClass();
        this.f66184d = kVar;
        this.f66185e = aVar;
        this.f66186f = com.bumptech.glide.d.Q();
        this.f66187g = new MutableLiveData();
        this.f66188h = "AddressChangeConfirmDialogViewModel";
        this.f66189i = LazyKt.lazy(new a(this, 0));
        this.f66190j = LazyKt.lazy(new a(this, 1));
        this.f66191k = LazyKt.lazy(new a(this, 2));
    }
}
