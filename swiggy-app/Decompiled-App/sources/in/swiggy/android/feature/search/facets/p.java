package in.swiggy.android.feature.search.facets;

import android.content.Context;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;

/* JADX INFO: loaded from: classes6.dex */
public final class p implements in.swiggy.android.mvvm.base.a, in.swiggy.android.view.filtergroup.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.k f50341a;
    public final a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.feature.home.b f50342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f50343d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f50344e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f50345f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f50346g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f50347h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final UIType f50348i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f50349j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f50350k;

    public p(in.swiggy.android.tejas.feature.listing.facets.model.k kVar, a aVar, in.swiggy.android.feature.home.b bVar, d dVar, d dVar2, d dVar3, d dVar4, a aVar2, UIType uIType, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.commonsui.utils.dls.j jVar) {
        this.f50341a = kVar;
        this.b = aVar;
        this.f50342c = bVar;
        this.f50343d = dVar;
        this.f50344e = dVar2;
        this.f50345f = dVar3;
        this.f50346g = dVar4;
        this.f50347h = aVar2;
        this.f50348i = uIType;
        this.f50349j = iVar;
        this.f50350k = jVar;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final in.swiggy.android.dls.filterchip.inline.p V(Context context) {
        context.getClass();
        in.swiggy.android.tejas.feature.listing.facets.model.k kVar = this.f50341a;
        return new in.swiggy.android.dls.filterchip.inline.p(new in.swiggy.android.dls.filterchip.inline.c(kVar.b(), kVar.c(), new in.swiggy.android.dls.filterchip.inline.r(kVar.a(), new in.swiggy.android.dls.imageloading.a(in.swiggy.android.commonsui.utils.dls.j.b(this.f50350k, false, null, null, false, false, 511), in.swiggy.android.commonsui.utils.dls.i.b(this.f50349j, BucketKey$BucketKeyValue.PASSIVE, null, 2)), false, new in.swiggy.android.feature.menuv2.viewmodel.c(8)), this.b, this.f50346g, this.f50343d, this.f50347h, this.f50342c, this.f50345f, this.f50344e), "more_filter", this.f50348i == UIType.SWIGGY_AI ? in.swiggy.android.dls.filterchip.inline.UIType.SWIGGY_AI : in.swiggy.android.dls.filterchip.inline.UIType.DEFAULT, new in.swiggy.android.feature.menuv2.viewmodel.c(9), 4);
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String getId() {
        return "more_filter";
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean isChecked() {
        return false;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final boolean m() {
        return false;
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final void onClick() {
    }

    @Override // in.swiggy.android.view.filtergroup.d
    public final String r0() {
        return null;
    }
}
