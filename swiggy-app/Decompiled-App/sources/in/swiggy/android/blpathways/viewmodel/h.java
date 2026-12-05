package in.swiggy.android.blpathways.viewmodel;

import androidx.databinding.ObservableBoolean;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.commonsui.utils.dls.j;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends f {
    @Override // in.swiggy.android.blpathways.viewmodel.f
    public final c S3(in.swiggy.android.tejas.feature.blpathways.model.c cVar, ObservableBoolean observableBoolean, in.swiggy.android.tejas.feature.blpathways.model.a aVar) {
        aVar.getClass();
        int iC = aVar.a().c();
        FtueBlPathwaysViewModel$createTabItem$1 ftueBlPathwaysViewModel$createTabItem$1 = new FtueBlPathwaysViewModel$createTabItem$1(1, this, h.class, "onTabClick", "onTabClick(Lin/swiggy/android/blpathways/viewmodel/BlPathwaysItemViewModel;)V", 0);
        BlPathwaysWidget.ViewType viewTypeE = aVar.a().e();
        in.swiggy.android.commonsui.utils.dls.i iVar = this.f30762d;
        iVar.getClass();
        j jVar = this.f30763e;
        jVar.getClass();
        in.swiggy.android.commons.utils.contextservice.c cVar2 = this.f30765g;
        cVar2.getClass();
        BusinessLine businessLine = this.f30764f;
        businessLine.getClass();
        dagger.b bVar = this.f30771m;
        bVar.getClass();
        Function0 function0 = this.f30768j;
        function0.getClass();
        in.swiggy.android.cappingsdk.b bVar2 = this.n;
        bVar2.getClass();
        kotlin.jvm.functions.d dVar = this.o;
        dVar.getClass();
        Function0 function1 = this.f30767i;
        function1.getClass();
        ArrayList arrayList = this.f30769k;
        arrayList.getClass();
        IFeatureFlags iFeatureFlags = this.f30770l;
        iFeatureFlags.getClass();
        viewTypeE.getClass();
        return new g(iC, iVar, jVar, cVar2, businessLine, ftueBlPathwaysViewModel$createTabItem$1, bVar, function0, bVar2, cVar, observableBoolean, dVar, function1, arrayList, iFeatureFlags, null, viewTypeE, false);
    }

    @Override // in.swiggy.android.blpathways.viewmodel.f
    public final void e4(c cVar) {
        cVar.getClass();
        R3(cVar);
    }
}
