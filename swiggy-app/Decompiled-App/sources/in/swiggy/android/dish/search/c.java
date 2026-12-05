package in.swiggy.android.dish.search;

import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mvvm.services.k;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f43817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f43818e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f43819f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f43820g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f43821h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f43822i;

    public c(boolean z, List list, in.swiggy.android.commons.utils.contextservice.c cVar, k kVar) {
        list.getClass();
        this.f43817d = z;
        this.f43818e = (b) CollectionsKt.W(0, list);
        this.f43819f = (b) CollectionsKt.W(1, list);
        this.f43820g = (b) CollectionsKt.W(2, list);
        int iD = (((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d() - (kVar.n(g.dimen_16dp) * 2)) - (kVar.n(g.dimen_12dp) * 2);
        int i2 = iD / 3;
        this.f43821h = i2;
        this.f43822i = kVar.n(g.dimen_12dp) + (iD - i2);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
    }
}
