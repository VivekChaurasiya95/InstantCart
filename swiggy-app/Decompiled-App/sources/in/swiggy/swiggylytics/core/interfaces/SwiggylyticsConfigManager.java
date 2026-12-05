package in.swiggy.swiggylytics.core.interfaces;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/interfaces/SwiggylyticsConfigManager;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface SwiggylyticsConfigManager {

    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DefaultImpls {
    }

    boolean a();

    String b();

    boolean c();

    int d();

    String e();

    boolean f();

    String g();

    String h();

    boolean i(int i2);

    int j();

    boolean k(int i2);

    int l();

    int m();

    default boolean n() {
        return false;
    }

    int o();

    String p();

    int q();

    boolean r();

    int s();
}
