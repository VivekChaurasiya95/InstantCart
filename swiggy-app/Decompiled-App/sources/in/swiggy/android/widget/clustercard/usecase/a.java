package in.swiggy.android.widget.clustercard.usecase;

import in.swiggy.android.instamart.repository.e;
import java.util.Map;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.n;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.scheduling.d;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f69495a;

    public a(e eVar) {
        eVar.getClass();
        this.f69495a = eVar;
    }

    public final Object a(String str, String str2, Map map, String str3, ContinuationImpl continuationImpl) {
        kotlinx.coroutines.scheduling.e eVar = o0.f88175a;
        return n.D(d.f88225a, new GetClusterCardsUseCase$invoke$2(this, str2, str3, str, map, null), continuationImpl);
    }
}
