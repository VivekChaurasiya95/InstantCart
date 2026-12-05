package in.swiggy.android.feature.dbbpopup.view.adapter;

import in.swiggy.android.tejas.feature.home.model.pageconfig.dbbpopup.ActionScrollToWidgetType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ScrollAdapter$onBindViewHolder$1 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        String str = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        ActionScrollToWidgetType actionScrollToWidgetType = (ActionScrollToWidgetType) obj3;
        str.getClass();
        actionScrollToWidgetType.getClass();
        j.w((j) this.receiver, str, iIntValue, actionScrollToWidgetType);
        return Unit.f87273a;
    }
}
