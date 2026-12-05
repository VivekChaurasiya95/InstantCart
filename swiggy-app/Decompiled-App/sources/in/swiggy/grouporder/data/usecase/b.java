package in.swiggy.grouporder.data.usecase;

import in.swiggy.android.tejas.coroutineUtils.e;
import java.util.List;
import kotlinx.coroutines.flow.g;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.grouporder.data.repository.a f84502a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(in.swiggy.grouporder.data.repository.a aVar) {
        super(0);
        aVar.getClass();
        this.f84502a = aVar;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final g a(Object obj) {
        in.swiggy.grouporder.data.models.a aVar = (in.swiggy.grouporder.data.models.a) obj;
        aVar.getClass();
        String groupCartId = aVar.getGroupCartId();
        in.swiggy.grouporder.data.repository.a aVar2 = this.f84502a;
        aVar2.getClass();
        groupCartId.getClass();
        List list = in.swiggy.grouporder.data.a.f84394a;
        return in.swiggy.grouporder.data.a.a(aVar2.f84500a.a(groupCartId));
    }
}
