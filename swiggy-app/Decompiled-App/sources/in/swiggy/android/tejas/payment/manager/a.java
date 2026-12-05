package in.swiggy.android.tejas.payment.manager;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66155a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f66155a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66155a;
        c cVar = this.b;
        Response response = (Response) obj;
        switch (i2) {
            case 0:
                return c.a(cVar, response);
            case 1:
                return c.c(cVar, response);
            default:
                return c.b(cVar, response);
        }
    }
}
