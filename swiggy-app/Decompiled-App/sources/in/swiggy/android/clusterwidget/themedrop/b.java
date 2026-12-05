package in.swiggy.android.clusterwidget.themedrop;

import androidx.lifecycle.MutableLiveData;
import in.swiggy.android.commons.utils.b0;
import in.swiggy.android.commonsui.ui.g;
import in.swiggy.android.mndutils.navigation.t1;
import in.swiggy.android.tejas.feature.home.model.pageconfig.l;
import in.swiggy.android.tejas.feature.home.model.pageconfig.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31278a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f31278a = i2;
        this.b = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0045  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        MutableLiveData mutableLiveData;
        l lVarA;
        int i2 = this.f31278a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                return new b0(((in.swiggy.android.commons.utils.contextservice.b) cVar.f31281d).f31949a, 13, new b(cVar, 3));
            case 1:
                return Integer.valueOf(cVar.f31280c.m(g.dimen_24dp));
            case 2:
                in.swiggy.android.discovery.pageskeleton.datamanager.b bVar = cVar.f31289l;
                if (bVar != null) {
                    z = ((in.swiggy.android.discovery.datamanager.c) bVar).D();
                }
                return Boolean.valueOf(z);
            default:
                if (((in.swiggy.android.commons.utils.contextservice.b) cVar.f31281d).J() && (mutableLiveData = cVar.f31279a) != null) {
                    m mVar = cVar.D;
                    mutableLiveData.setValue(new in.swiggy.android.commons.utils.l(new t1((mVar == null || (lVarA = mVar.a()) == null) ? null : lVarA.i(), cVar.f31284g)));
                }
                return Unit.f87273a;
        }
    }
}
