package in.swiggy.android.tejas.feature.search;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66148a;
    public final /* synthetic */ c b;

    public /* synthetic */ a(c cVar, int i2) {
        this.f66148a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66148a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                return c.b(cVar, (Response) obj);
            case 1:
                return c.e(cVar, (Throwable) obj);
            case 2:
                return c.h(cVar, (Response) obj);
            case 3:
                return c.d(cVar, (Throwable) obj);
            case 4:
                return c.a(cVar, (Throwable) obj);
            case 5:
                return c.g(cVar, (Response) obj);
            case 6:
                return c.f(cVar, (Throwable) obj);
            default:
                return c.c(cVar, (Response) obj);
        }
    }
}
