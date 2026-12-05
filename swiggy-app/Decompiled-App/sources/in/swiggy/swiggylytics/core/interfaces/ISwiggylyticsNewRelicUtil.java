package in.swiggy.swiggylytics.core.interfaces;

import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/interfaces/ISwiggylyticsNewRelicUtil;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface ISwiggylyticsNewRelicUtil {
    void a(String str, LinkedHashMap linkedHashMap);

    void b(String str, HashMap map);
}
