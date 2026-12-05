package in.swiggy.android.blpathways;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.swiggy.gandalf.widgets.v2.BlPathwaysWidget;
import in.swiggy.android.commons.utils.l;
import in.swiggy.android.mndutils.navigation.l4;
import in.swiggy.android.mndutils.navigation.r0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BlPathwaysUseCase$viewModel$2$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.blpathways.viewmodel.c, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.tejas.feature.blpathways.model.b bVarA;
        in.swiggy.android.tejas.feature.blpathways.model.c cVar;
        in.swiggy.android.blpathways.viewmodel.c cVar2 = (in.swiggy.android.blpathways.viewmodel.c) obj;
        cVar2.getClass();
        e eVar = (e) this.receiver;
        MutableLiveData mutableLiveData = eVar.v;
        in.swiggy.android.blpathways.viewmodel.c cVar3 = eVar.x;
        BlPathwaysWidget.ViewType viewTypeE = null;
        String strI = (cVar3 == null || (cVar = cVar3.f30751l) == null) ? null : cVar.i();
        in.swiggy.android.tejas.feature.blpathways.model.c cVar4 = cVar2.f30751l;
        if (!Intrinsics.e(strI, cVar4.i())) {
            String strC = cVar4.c();
            eVar.t.i(cVar2);
            boolean zO = com.facebook.appevents.j.O(Uri.parse(strC).getQueryParameter("excludeTab"), false);
            if (zO) {
                mutableLiveData.setValue(new l(new r0(strC, null, null)));
            }
            if (!zO) {
                eVar.e().R3(cVar2);
                eVar.x = cVar2;
                in.swiggy.android.clusterwidget.masthead.d dVar = eVar.p;
                boolean z = eVar.e().w.b;
                in.swiggy.android.tejas.feature.blpathways.model.a aVar = eVar.y;
                if (aVar != null && (bVarA = aVar.a()) != null) {
                    viewTypeE = bVarA.e();
                }
                boolean zE = Intrinsics.e(viewTypeE, BlPathwaysWidget.ViewType.VIEW_TYPE_VERTICAL.INSTANCE);
                int iX3 = eVar.e().X3();
                int iU3 = eVar.e().U3();
                String strC2 = cVar4.c();
                strC2.getClass();
                dVar.b = z;
                dVar.f31245c = zE;
                dVar.f31247e = iX3;
                dVar.f31248f = iU3;
                dVar.f31249g = strC2;
                eVar.d().d(cVar2);
                eVar.r.invoke(cVar2.u);
                mutableLiveData.setValue(new l(new l4(eVar.f())));
                eVar.f30603f.invoke();
            }
        }
        return Unit.f87273a;
    }
}
