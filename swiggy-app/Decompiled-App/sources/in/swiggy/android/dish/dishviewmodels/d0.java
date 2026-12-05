package in.swiggy.android.dish.dishviewmodels;

import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.menucommons.datamodel.h1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f43522a;
    public in.swiggy.android.listingkit.interfaces.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public h1 f43523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f43524d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.c f43525e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.dls.componentkit.menuitem.usecase.a f43526f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.apputils.usecase.d f43527g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.dishkit.interfaces.a f43528h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public IFeatureFlags f43529i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.j f43530j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.commonsui.utils.dls.i f43531k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.commons.utils.a f43532l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.differentialapps.b f43533m;
    public in.swiggy.android.dish.badge.d n;
    public in.swiggy.android.apputils.c0 o;

    public d0(v vVar) {
        vVar.getClass();
        this.f43522a = vVar;
    }

    public final in.swiggy.android.commons.utils.a a() {
        in.swiggy.android.commons.utils.a aVar = this.f43532l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("appBuildDetails");
        throw null;
    }

    public final in.swiggy.android.commonsui.utils.dls.i b() {
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f43531k;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.l("dlsImageLoader");
        throw null;
    }

    public final in.swiggy.android.commonsui.utils.dls.j c() {
        in.swiggy.android.commonsui.utils.dls.j jVar = this.f43530j;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.l("dlsImageUrlBuilder");
        throw null;
    }

    public final IFeatureFlags d() {
        IFeatureFlags iFeatureFlags = this.f43529i;
        if (iFeatureFlags != null) {
            return iFeatureFlags;
        }
        Intrinsics.l("featureFlags");
        throw null;
    }
}
