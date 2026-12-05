package in.swiggy.android.cappingsdk.periodic;

import android.content.SharedPreferences;
import in.swiggy.android.cappingsdk.periodic.usecases.d;
import in.swiggy.android.network.interceptors.v;
import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f30967a;
    public final in.swiggy.android.cappingsdk.periodic.sdk.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f30968c;

    public b(in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.cappingsdk.periodic.sdk.a aVar2, SharedPreferences sharedPreferences) {
        aVar.getClass();
        sharedPreferences.getClass();
        this.f30967a = aVar;
        this.b = aVar2;
        this.f30968c = sharedPreferences;
    }

    public final Object a(a aVar, ContinuationImpl continuationImpl) {
        if (!v.t(this.f30968c, "enable_periodic_frequency_capping", "true")) {
            return Boolean.FALSE;
        }
        String strA = ((f) this.f30967a).A();
        strA.getClass();
        return ((d) this.b.f31013a.getF87262a()).a(in.swiggy.android.widget.instamart.grid.di.a.r(aVar, strA), continuationImpl);
    }
}
