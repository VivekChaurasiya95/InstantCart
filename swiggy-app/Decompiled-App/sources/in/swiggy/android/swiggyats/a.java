package in.swiggy.android.swiggyats;

import android.content.SharedPreferences;
import com.facebook.appevents.internal.e;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.mxn.swiggyats.c;
import in.swiggy.android.repositories.saveablecontexts.f;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final dagger.a f64711a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dagger.a f64712c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final dagger.a f64713d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f64714e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f64715f;

    public a(dagger.a aVar, dagger.a aVar2, dagger.a aVar3, dagger.a aVar4) {
        aVar.getClass();
        aVar2.getClass();
        aVar3.getClass();
        aVar4.getClass();
        this.f64711a = aVar;
        this.b = aVar2;
        this.f64712c = aVar3;
        this.f64713d = aVar4;
        this.f64715f = LazyKt.lazy(new in.swiggy.android.nux.feature.fraudDetection.a(22));
    }

    public final void a(String str) {
        if (str != null) {
            String str2 = !StringsKt.T(str) ? str : null;
            if (str2 != null) {
                dagger.a aVar = this.b;
                ((SharedPreferences) aVar.get()).edit().remove("swuid").apply();
                Object obj = aVar.get();
                obj.getClass();
                e.P((SharedPreferences) obj, "swuid", str2);
                ((f) ((in.swiggy.android.repositories.interfaces.a) this.f64711a.get())).m0(str2);
                w.e("ATSService", str);
            }
        }
    }
}
