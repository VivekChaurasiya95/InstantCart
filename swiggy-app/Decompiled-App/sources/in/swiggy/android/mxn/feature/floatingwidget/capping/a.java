package in.swiggy.android.mxn.feature.floatingwidget.capping;

import in.swiggy.android.cappingsdk.b;
import in.swiggy.android.network.interceptors.v;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f58833a;
    public final in.swiggy.android.cappingsdk.periodic.b b;

    public a(b bVar, in.swiggy.android.cappingsdk.periodic.b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        this.f58833a = bVar;
        this.b = bVar2;
    }

    public final Object a(String str, SuspendLambda suspendLambda) {
        in.swiggy.android.cappingsdk.periodic.b bVar = this.b;
        return v.t(bVar.f30968c, "enable_periodic_frequency_capping", "true") ? ((in.swiggy.android.cappingsdk.periodic.usecases.b) bVar.b.f31015d.getF87262a()).a(str, suspendLambda) : new Integer(0);
    }
}
