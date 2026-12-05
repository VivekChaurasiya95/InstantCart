package in.swiggy.swiggylytics.core.metadata;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/EventMetaDao;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface EventMetaDao {
    void a(ArrayList arrayList);

    void b(int i2, int i3, long j2, List list);

    void c(long j2, List list);

    void d(int i2, int i3, int i4, long j2, String str, String str2);

    int e(List list);
}
