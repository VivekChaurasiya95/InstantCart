package in.swiggy.android.widget.instamart.item.kit.helpers;

import androidx.concurrent.futures.q;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.instamart.usecase.c f74427a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f74428c;

    public l(in.swiggy.android.instamart.usecase.c cVar, dagger.a aVar) {
        aVar.getClass();
        this.f74427a = cVar;
        this.b = aVar;
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        this.f74428c = n.a(kotlinx.coroutines.internal.m.f88127a.f87714d.plus(in.swiggy.android.commons.utils.f.d()).plus(in.swiggy.android.commons.utils.f.c()));
    }

    public final void a(String str, Set set, in.swiggy.android.imCart.listeners.k kVar, Function1 function1) {
        str.getClass();
        kVar.getClass();
        n.w(this.f74428c, null, null, new PreSelectService$togglePreSelect$1(set, str, kVar, function1, this, null), 3);
    }
}
