package in.swiggy.android.tejas.feature.relevance;

import kotlin.jvm.functions.Function1;
import retrofit2.Response;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f66147a;
    public final /* synthetic */ b b;

    public /* synthetic */ a(b bVar, int i2) {
        this.f66147a = i2;
        this.b = bVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f66147a;
        b bVar = this.b;
        switch (i2) {
            case 0:
                return b.a(bVar, (Response) obj);
            default:
                return b.b(bVar, (Throwable) obj);
        }
    }
}
