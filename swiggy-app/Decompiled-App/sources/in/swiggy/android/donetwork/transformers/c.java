package in.swiggy.android.donetwork.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import in.swiggy.android.tejas.feature.listing.l;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends in.swiggy.android.tejas.coroutineUtils.d implements in.swiggy.android.tejas.commons.transformers.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.commons.transformers.c f47218a;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.f47218a = cVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        return new f0(new DineoutModelV2Transformer$execute$1(this, response, null));
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        return (l) this.f47218a.transform(response);
    }
}
