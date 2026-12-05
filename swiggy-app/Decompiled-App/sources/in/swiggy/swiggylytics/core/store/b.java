package in.swiggy.swiggylytics.core.store;

import in.swiggy.swiggylytics.core.models.enums.CustomEventType;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f85675a;
    public final /* synthetic */ CustomEventType b;

    public /* synthetic */ b(CommonEventsDao_Impl commonEventsDao_Impl, CustomEventType customEventType, int i2) {
        this.f85675a = i2;
        this.b = customEventType;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Exception {
        int i2;
        int i3 = this.f85675a;
        CustomEventType customEventType = this.b;
        androidx.sqlite.a aVar = (androidx.sqlite.a) obj;
        switch (i3) {
            case 0:
                aVar.getClass();
                androidx.sqlite.c cVarU1 = aVar.u1("select count(*) from common_event where event_type = ?");
                try {
                    customEventType.getClass();
                    cVarU1.y(1, customEventType.name());
                    i2 = cVarU1.s1() ? (int) cVarU1.getLong(0) : 0;
                } finally {
                    cVarU1.close();
                }
                break;
            default:
                aVar.getClass();
                androidx.sqlite.c cVarU2 = aVar.u1("SELECT COUNT(*) FROM common_event WHERE event_type = ? AND is_in_memory=1");
                try {
                    customEventType.getClass();
                    cVarU2.y(1, customEventType.name());
                    i2 = cVarU2.s1() ? (int) cVarU2.getLong(0) : 0;
                } finally {
                    cVarU2.close();
                }
                break;
        }
        return Integer.valueOf(i2);
    }
}
