package in.swiggy.swiggylytics.core.eventHandler;

import in.swiggy.swiggylytics.core.models.Batch;
import io.reactivex.j;
import java.util.ArrayList;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/eventHandler/IEventStorage;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IEventStorage {
    int a();

    void b();

    int d();

    j e(int i2);

    void f(ArrayList arrayList);

    void g(Batch batch);

    j h(long j2);

    j i(int i2);

    int j();

    j k(Batch batch);

    int l();

    void m(ArrayList arrayList);
}
