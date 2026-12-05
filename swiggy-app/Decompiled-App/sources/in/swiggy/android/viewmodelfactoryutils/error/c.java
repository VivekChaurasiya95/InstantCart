package in.swiggy.android.viewmodelfactoryutils.error;

import in.swiggy.android.discovery.usecases.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.viewmodelfactoryutils.f f68391a;
    public final e0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f68392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.commons.utils.contextservice.c f68393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public in.swiggy.android.mvvm.services.k f68394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public in.swiggy.android.analytics.interfaces.a f68395f;

    public c(in.swiggy.android.viewmodelfactoryutils.f fVar, e0 e0Var, e0 e0Var2, String str) {
        fVar.getClass();
        str.getClass();
        this.f68391a = fVar;
        this.b = e0Var;
        this.f68392c = e0Var2;
    }

    public final in.swiggy.android.mvvm.services.k a() {
        in.swiggy.android.mvvm.services.k kVar = this.f68394e;
        if (kVar != null) {
            return kVar;
        }
        Intrinsics.l("resourcesService");
        throw null;
    }
}
