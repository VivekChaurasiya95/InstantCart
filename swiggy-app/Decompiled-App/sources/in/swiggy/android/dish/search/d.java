package in.swiggy.android.dish.search;

import in.swiggy.android.mvvm.services.k;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f43823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k f43824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f43825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f43826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f43827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f43828i;

    public d(List list, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        list.getClass();
        this.f43823d = cVar;
        this.f43824e = kVar;
        this.f43825f = (b) CollectionsKt.W(0, list);
        this.f43826g = (b) CollectionsKt.W(1, list);
        this.f43827h = (b) CollectionsKt.W(2, list);
        this.f43828i = LazyKt.lazy(new in.swiggy.android.dataencryption.c(this, 15));
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
