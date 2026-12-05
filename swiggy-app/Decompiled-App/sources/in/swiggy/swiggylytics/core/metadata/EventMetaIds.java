package in.swiggy.swiggylytics.core.metadata;

import in.swiggy.swiggylytics.core.eventHandler.CommonEventTable;
import in.swiggy.swiggylytics.core.store.EventTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lin/swiggy/swiggylytics/core/metadata/EventMetaIds;", "", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class EventMetaIds {
    public static final List a(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            CommonEventTable commonEventTable = (CommonEventTable) it.next();
            String str = commonEventTable != null ? commonEventTable.b : null;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }

    public static final List b(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EventTable eventTable = (EventTable) it.next();
            String str = eventTable != null ? eventTable.b : null;
            if (str != null) {
                arrayList2.add(str);
            }
        }
        return arrayList2;
    }
}
