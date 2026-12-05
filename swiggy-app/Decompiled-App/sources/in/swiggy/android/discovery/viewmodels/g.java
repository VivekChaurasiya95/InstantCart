package in.swiggy.android.discovery.viewmodels;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.tejas.oldapi.network.responses.a0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43251a;
    public final /* synthetic */ i b;

    public /* synthetic */ g(i iVar, int i2) {
        this.f43251a = i2;
        this.b = iVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f43251a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                in.swiggy.koordinates.core.c cVar = (in.swiggy.koordinates.core.c) obj;
                cVar.getClass();
                String str = cVar.f85052g;
                if (str == null) {
                    str = "";
                }
                String str2 = cVar.f85051f;
                iVar.t(str, str2 != null ? str2 : "");
                break;
            case 1:
                in.swiggy.koordinates.core.c cVar2 = (in.swiggy.koordinates.core.c) obj;
                cVar2.getClass();
                iVar.v(new in.swiggy.android.swiggylocation.helpers.a(cVar2.f85048c, null, cVar2.f85049d, cVar2.f85050e, cVar2.f85052g));
                break;
            default:
                MutableLiveData mutableLiveData = iVar.b0;
                a0 refundStatusDetails = ((in.swiggy.android.tejas.oldapi.network.responses.p) obj).getRefundStatusDetails();
                mutableLiveData.postValue(Integer.valueOf(Intrinsics.e(refundStatusDetails != null ? Boolean.valueOf(refundStatusDetails.getIsUserRefundStatusChanged()) : null, Boolean.TRUE) ? 0 : 8));
                iVar.n0.f(iVar.o());
                break;
        }
        return Unit.f87273a;
    }
}
