package in.swiggy.android.cappingsdk;

import android.content.SharedPreferences;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.tejas.commons.feature.home.model.CappingMode;
import in.swiggy.android.tejas.commons.feature.home.model.FrequencyCapping;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30838a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f30839c;

    public b(in.swiggy.android.repositories.interfaces.a aVar, dagger.a aVar2, SharedPreferences sharedPreferences) {
        aVar.getClass();
        aVar2.getClass();
        sharedPreferences.getClass();
        this.f30838a = aVar;
        this.b = aVar2;
        this.f30839c = sharedPreferences;
    }

    public final Object a(a aVar, SuspendLambda suspendLambda) {
        if (b()) {
            FrequencyCapping frequencyCappingC = aVar != null ? aVar.c() : null;
            if (frequencyCappingC != null && frequencyCappingC.getCappingEnabled()) {
                return ((in.swiggy.android.cappingsdk.core.b) this.b.get()).c(aVar.c().getCappingMode(), aVar.a(), ((in.swiggy.android.repositories.saveablecontexts.f) this.f30838a).A(), suspendLambda);
            }
        }
        return Boolean.TRUE;
    }

    public final boolean b() {
        return v.t(this.f30839c, "enable_frequency_capping", in.swiggy.android.tejas.feature.listing.v.DISABLE_PARALLEL_TRANSFORMATION_DEFAULT);
    }

    public final void c(CappingMode cappingMode, a aVar) {
        cappingMode.getClass();
        if (b()) {
            FrequencyCapping frequencyCappingC = aVar != null ? aVar.c() : null;
            if (frequencyCappingC != null && frequencyCappingC.getCappingEnabled() && Intrinsics.e(frequencyCappingC.getCappingMode(), cappingMode.name())) {
                ((in.swiggy.android.cappingsdk.core.b) this.b.get()).d(new in.swiggy.android.cappingsdk.data.models.a(aVar.a(), ((in.swiggy.android.repositories.saveablecontexts.f) this.f30838a).A(), aVar.b(), aVar.d(), frequencyCappingC.getCappingMode()));
            }
        }
    }
}
