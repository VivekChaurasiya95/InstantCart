package in.swiggy.android.feature.dbbpopup.view;

import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class BottomBarPopup$setupViewPager$1$1 extends FunctionReferenceImpl implements Function2<String, ActionScrollToWidgetType, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        ActionScrollToWidgetType actionScrollToWidgetType = (ActionScrollToWidgetType) obj2;
        str.getClass();
        actionScrollToWidgetType.getClass();
        BottomBarPopup bottomBarPopup = (BottomBarPopup) this.receiver;
        int i2 = BottomBarPopup.f48373i;
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar = bottomBarPopup.f48378f;
        if (aVar != null) {
            aVar.a();
        }
        in.swiggy.android.feature.dbbpopup.view.utils.timer.a aVar2 = bottomBarPopup.f48379g;
        if (aVar2 != null) {
            aVar2.a();
        }
        bottomBarPopup.a();
        in.swiggy.android.feature.dbbpopup.datamodel.b bVar = bottomBarPopup.f48377e;
        if (bVar != null) {
            bVar.p.invoke(str, actionScrollToWidgetType);
        }
        return Unit.f87273a;
    }
}
