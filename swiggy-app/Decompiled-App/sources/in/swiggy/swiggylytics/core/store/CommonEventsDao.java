package in.swiggy.swiggylytics.core.store;

import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bg\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lin/swiggy/swiggylytics/core/store/CommonEventsDao;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface CommonEventsDao {
    int a();

    void b();

    void c(int i2);

    int f();

    int g(List list);

    void h(CommonEventTable[] commonEventTableArr);

    int i(CustomEventType customEventType);

    void j(CommonEventTable[] commonEventTableArr);

    List k(CustomEventType customEventType);

    int l(CustomEventType customEventType);

    List m(int i2, CustomEventType customEventType);
}
