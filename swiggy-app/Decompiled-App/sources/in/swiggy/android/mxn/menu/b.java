package in.swiggy.android.mxn.menu;

import androidx.databinding.ObservableArrayList;
import androidx.databinding.ObservableBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class b implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f59999a;
    public final /* synthetic */ c b;

    public /* synthetic */ b(c cVar, int i2) {
        this.f59999a = i2;
        this.b = cVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.f59999a;
        c cVar = this.b;
        switch (i2) {
            case 0:
                ObservableArrayList observableArrayList = cVar.s;
                int size = observableArrayList.size();
                in.swiggy.android.commons.utils.contextservice.c cVar2 = cVar.f60006j;
                if (cVar2 == null) {
                    Intrinsics.l("contextService");
                    throw null;
                }
                ObservableBoolean observableBoolean = cVar.f60003g;
                in.swiggy.android.differentialapps.b bVar = cVar.o;
                if (bVar == null) {
                    Intrinsics.l("differentialAppExperienceProvider");
                    throw null;
                }
                dagger.a aVar = cVar.q;
                if (aVar == null) {
                    Intrinsics.l("appBuildDetails");
                    throw null;
                }
                in.swiggy.android.commons.utils.a aVar2 = (in.swiggy.android.commons.utils.a) aVar.get();
                observableBoolean.getClass();
                return new a(null, cVar2, observableBoolean, size, bVar, observableArrayList, aVar2);
            case 1:
                in.swiggy.android.mxn.grid.helpers.a aVar3 = cVar.f60004h;
                if (aVar3 != null) {
                    aVar3.c();
                }
                return Boolean.FALSE;
            case 2:
                in.swiggy.android.mxn.grid.helpers.a aVar4 = cVar.f60004h;
                if (aVar4 == null) {
                    return null;
                }
                aVar4.d(100.0f);
                return Unit.f87273a;
            case 3:
                ObservableBoolean observableBoolean2 = cVar.f60003g;
                observableBoolean2.f(false);
                observableBoolean2.b();
                in.swiggy.android.mxn.grid.helpers.a aVar5 = cVar.f60004h;
                if (aVar5 == null) {
                    return null;
                }
                aVar5.d(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                return Unit.f87273a;
            default:
                ObservableBoolean observableBoolean3 = cVar.f60003g;
                observableBoolean3.f(true);
                observableBoolean3.b();
                return Unit.f87273a;
        }
    }
}
