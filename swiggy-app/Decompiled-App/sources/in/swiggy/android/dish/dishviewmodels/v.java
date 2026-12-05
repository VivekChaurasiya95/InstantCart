package in.swiggy.android.dish.dishviewmodels;

import android.content.SharedPreferences;
import in.swiggy.android.repositories.cart.services.ICartServiceProvider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICartServiceProvider f43696a;
    public in.swiggy.android.mvvm.services.k b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f43697c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SharedPreferences f43698d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.apputils.f f43699e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f43700f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.commonsui.view.fonts.d f43701g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f43702h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.listingkit.handlers.a f43703i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.dish.impl.c f43704j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.b f43705k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public in.swiggy.android.dish.impl.a f43706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public in.swiggy.android.apputils.configurablerating.b f43707m;
    public long n;

    public v(ICartServiceProvider iCartServiceProvider) {
        this.f43696a = iCartServiceProvider;
    }

    public final in.swiggy.android.commons.utils.contextservice.c a() {
        in.swiggy.android.commons.utils.contextservice.c cVar = this.f43697c;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.l("contextService");
        throw null;
    }

    public final in.swiggy.android.dish.impl.a b() {
        in.swiggy.android.dish.impl.a aVar = this.f43706l;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.l("dishClickNavigationService");
        throw null;
    }

    public final in.swiggy.android.apputils.f c() {
        in.swiggy.android.apputils.f fVar = this.f43699e;
        if (fVar != null) {
            return fVar;
        }
        Intrinsics.l("flowUtil");
        throw null;
    }

    public final in.swiggy.android.mvvm.services.k d() {
        in.swiggy.android.mvvm.services.k kVar = this.b;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }

    public final SharedPreferences e() {
        SharedPreferences sharedPreferences = this.f43698d;
        if (sharedPreferences != null) {
            return sharedPreferences;
        }
        Intrinsics.l("sharedPreferences");
        throw null;
    }

    public final in.swiggy.android.repositories.interfaces.b f() {
        in.swiggy.android.repositories.interfaces.b bVar = this.f43705k;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.l("xpExperimentContext");
        throw null;
    }
}
