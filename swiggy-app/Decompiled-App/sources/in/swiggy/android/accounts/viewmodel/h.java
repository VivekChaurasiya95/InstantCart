package in.swiggy.android.accounts.viewmodel;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29725a;
    public final /* synthetic */ m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ArrayList f29726c;

    public /* synthetic */ h(m mVar, ArrayList arrayList, int i2) {
        this.f29725a = i2;
        this.b = mVar;
        this.f29726c = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f29725a;
        ArrayList<in.swiggy.android.accounts.components.data.header.k> arrayList = this.f29726c;
        m mVar = this.b;
        switch (i2) {
            case 0:
                MutableLiveData mutableLiveData = mVar.x3;
                mutableLiveData.setValue(Boolean.valueOf(!Intrinsics.e(mutableLiveData.getValue(), Boolean.TRUE)));
                com.google.android.material.internal.l lVarA = mVar.M.a();
                String strL4 = mVar.L4();
                String strM4 = mVar.M4();
                String strI4 = mVar.I4();
                strL4.getClass();
                strM4.getClass();
                strI4.getClass();
                lVarA.x(new in.swiggy.android.analytics_sdk.event.senders.kmm.b(strM4, strI4, strL4, 0));
                for (in.swiggy.android.accounts.components.data.header.k kVar : arrayList) {
                    kVar.f29352d.invoke(kVar);
                }
                break;
            case 1:
                if (mVar.D2) {
                    MutableLiveData mutableLiveData2 = mVar.x3;
                    mutableLiveData2.setValue(Boolean.valueOf(!Intrinsics.e(mutableLiveData2.getValue(), Boolean.TRUE)));
                    mVar.t4();
                    mVar.u5();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        in.swiggy.android.accounts.components.data.header.p pVar = (in.swiggy.android.accounts.components.data.header.p) it.next();
                        pVar.f29370d.invoke(pVar);
                    }
                } else {
                    mVar.f5();
                }
                break;
            default:
                if (mVar.D2) {
                    MutableLiveData mutableLiveData3 = mVar.x3;
                    mutableLiveData3.setValue(Boolean.valueOf(!Intrinsics.e(mutableLiveData3.getValue(), Boolean.TRUE)));
                    mVar.t4();
                    mVar.u5();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        in.swiggy.android.accounts.components.data.header.i iVar = (in.swiggy.android.accounts.components.data.header.i) it2.next();
                        iVar.f29339d.invoke(iVar);
                    }
                } else {
                    mVar.f5();
                }
                break;
        }
        return Unit.f87273a;
    }
}
