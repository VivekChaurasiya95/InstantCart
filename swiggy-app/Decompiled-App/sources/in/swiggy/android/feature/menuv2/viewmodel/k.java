package in.swiggy.android.feature.menuv2.viewmodel;

import android.graphics.drawable.Drawable;
import in.swiggy.android.tejas.commons.listing.grid.model.GridHeaderData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class k extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.pageheader.model.a f49599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final GridHeaderData f49600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f49601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f49602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f49603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f49604i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f49605j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f49606k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Lazy f49607l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f49608m;

    public k(in.swiggy.android.tejas.feature.listing.pageheader.model.a aVar) {
        aVar.getClass();
        this.f49599d = aVar;
        this.f49600e = aVar.getData();
        this.f49607l = LazyKt.lazy(new j(this, 0));
        this.f49608m = new j(this, 1);
    }

    @Override // in.swiggy.android.mvvm.aarch.a, in.swiggy.android.mvvm.base.a
    public final void init() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f49603h;
        if (cVar == null) {
            Intrinsics.l("contextService");
            throw null;
        }
        int iD = ((in.swiggy.android.commons.utils.contextservice.b) cVar).b.d();
        this.f49605j = iD;
        this.f49606k = (int) (iD * 1.0f);
        in.swiggy.android.mvvm.services.k kVar = this.f49601f;
        if (kVar == null) {
            Intrinsics.l("resourceService");
            throw null;
        }
        Drawable drawableF = kVar.f(com.bumptech.glide.d.Q());
        drawableF.getClass();
        this.f49604i = drawableF;
    }
}
