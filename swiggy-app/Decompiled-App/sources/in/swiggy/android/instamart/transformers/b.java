package in.swiggy.android.instamart.transformers;

import androidx.navigation.v;
import com.swiggy.instamartgateway.discovery.v1.EvaluatePageResponse;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.coroutineUtils.d;
import in.swiggy.android.tejas.feature.listing.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f54154a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v f54155c;

    public b(c cVar, in.swiggy.android.analytics.newrelic.b bVar) {
        cVar.getClass();
        bVar.getClass();
        this.f54154a = cVar;
        this.b = bVar;
        v vVar = new v();
        vVar.f11093a = "";
        vVar.b = "";
        vVar.f11094c = "";
        this.f54155c = vVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        return new f0(new InstamartModelTransformer$execute$1(this, evaluatePageResponse, null));
    }

    public final void c(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        v vVar = this.f54155c;
        vVar.getClass();
        vVar.f11093a = str;
        vVar.b = str2;
        vVar.f11094c = str3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        EvaluatePageResponse evaluatePageResponse = (EvaluatePageResponse) obj;
        evaluatePageResponse.getClass();
        return (l) this.f54154a.transform(evaluatePageResponse);
    }
}
