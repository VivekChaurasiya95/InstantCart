package in.swiggy.grouporder.data.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import in.swiggy.grouporder.data.models.CreateGroupCartRequest;
import in.swiggy.grouporder.data.models.c;
import in.swiggy.grouporder.data.models.f;
import java.util.List;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes8.dex */
public final class a extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f84501a;
    public final in.swiggy.grouporder.data.repository.a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(in.swiggy.grouporder.data.repository.a aVar, int i2) {
        super(0);
        this.f84501a = i2;
        aVar.getClass();
        switch (i2) {
            case 1:
                super(0);
                this.b = aVar;
                break;
            case 2:
                super(0);
                this.b = aVar;
                break;
            case 3:
                super(0);
                this.b = aVar;
                break;
            case 4:
                super(0);
                this.b = aVar;
                break;
            case 5:
                super(0);
                this.b = aVar;
                break;
            default:
                this.b = aVar;
                break;
        }
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        int i2 = this.f84501a;
        in.swiggy.grouporder.data.repository.a aVar = this.b;
        switch (i2) {
            case 0:
                CreateGroupCartRequest createGroupCartRequest = (CreateGroupCartRequest) obj;
                createGroupCartRequest.getClass();
                aVar.getClass();
                List list = in.swiggy.grouporder.data.a.f84394a;
                return in.swiggy.grouporder.data.a.a(aVar.f84500a.c(createGroupCartRequest));
            case 1:
                in.swiggy.grouporder.data.models.a aVar2 = (in.swiggy.grouporder.data.models.a) obj;
                aVar2.getClass();
                return aVar.a(aVar2.getGroupCartId(), aVar2.getCom.newrelic.agent.android.analytics.AnalyticsAttribute.USER_ID_ATTRIBUTE java.lang.String());
            case 2:
                c cVar = (c) obj;
                cVar.getClass();
                aVar.getClass();
                List list2 = in.swiggy.grouporder.data.a.f84394a;
                return in.swiggy.grouporder.data.a.a(aVar.f84500a.e(cVar));
            case 3:
                in.swiggy.grouporder.data.models.a aVar3 = (in.swiggy.grouporder.data.models.a) obj;
                aVar3.getClass();
                return aVar.a(aVar3.getGroupCartId(), aVar3.getCom.newrelic.agent.android.analytics.AnalyticsAttribute.USER_ID_ATTRIBUTE java.lang.String());
            case 4:
                in.swiggy.grouporder.data.models.e eVar = (in.swiggy.grouporder.data.models.e) obj;
                eVar.getClass();
                aVar.getClass();
                List list3 = in.swiggy.grouporder.data.a.f84394a;
                return in.swiggy.grouporder.data.a.a(aVar.f84500a.b(eVar));
            default:
                f fVar = (f) obj;
                fVar.getClass();
                aVar.getClass();
                List list4 = in.swiggy.grouporder.data.a.f84394a;
                return in.swiggy.grouporder.data.a.a(aVar.f84500a.d(fVar));
        }
    }
}
