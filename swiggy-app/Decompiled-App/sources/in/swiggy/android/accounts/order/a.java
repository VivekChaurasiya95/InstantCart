package in.swiggy.android.accounts.order;

import androidx.camera.core.imagecapture.k;
import in.swiggy.android.tejas.e;
import in.swiggy.android.tejas.r;
import io.reactivex.t;
import kotlin.jvm.functions.Function1;
import org.slf4j.helpers.g;
import retrofit2.Response;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29628a;
    public final /* synthetic */ k b;

    public /* synthetic */ a(k kVar, int i2) {
        this.f29628a = i2;
        this.b = kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f29628a;
        k kVar = this.b;
        switch (i2) {
            case 0:
                Response response = (Response) obj;
                response.getClass();
                return r.INSTANCE.b(response, (in.swiggy.android.tejas.api.c) kVar.f1367e, (b) kVar.f1366d, (in.swiggy.android.tejas.commons.transformers.c) kVar.b);
            case 1:
                Throwable th = (Throwable) obj;
                th.getClass();
                String strB0 = g.b0("OrderHistoryManager", th);
                Object obj2 = kVar.f1368f;
                return t.b(new in.swiggy.android.tejas.g(e.a(th), null, strB0, 14));
            case 2:
                Response response2 = (Response) obj;
                response2.getClass();
                return r.INSTANCE.b(response2, (in.swiggy.android.tejas.api.c) kVar.f1367e, (b) kVar.f1366d, (in.swiggy.android.tejas.commons.transformers.c) kVar.b);
            default:
                Throwable th2 = (Throwable) obj;
                th2.getClass();
                String strB1 = g.b0("OrderHistoryManager", th2);
                Object obj3 = kVar.f1368f;
                return t.b(new in.swiggy.android.tejas.g(e.a(th2), null, strB1, 14));
        }
    }
}
