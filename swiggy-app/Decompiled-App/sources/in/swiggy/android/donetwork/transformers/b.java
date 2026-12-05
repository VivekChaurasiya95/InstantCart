package in.swiggy.android.donetwork.transformers;

import com.swiggy.gandalf.widgets.v2.Response;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends in.swiggy.android.tejas.coroutineUtils.b {
    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        Response response = (Response) obj;
        response.getClass();
        return new f0(new DineoutErrorV2Transformer$execute$1(this, response, null));
    }
}
