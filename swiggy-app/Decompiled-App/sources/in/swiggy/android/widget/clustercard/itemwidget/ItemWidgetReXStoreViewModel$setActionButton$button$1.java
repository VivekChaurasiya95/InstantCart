package in.swiggy.android.widget.clustercard.itemwidget;

import android.view.View;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ItemWidgetReXStoreViewModel$setActionButton$button$1 extends FunctionReferenceImpl implements Function1<List<? extends in.swiggy.dls.im.componentkit.items.tooltip.e>, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        CKToolTipType cKToolTipType;
        List list = (List) obj;
        list.getClass();
        final r rVar = (r) this.receiver;
        rVar.getClass();
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            cKToolTipType = ((in.swiggy.dls.im.componentkit.items.tooltip.e) next).f84155a;
            if (cKToolTipType == CKToolTipType.RE_X_PRESELECT_AWARENESS) {
                break;
            }
        } while (cKToolTipType != CKToolTipType.RE_X_PRESELECT_INTERACTION);
        in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) next;
        if (eVar != null) {
            rVar.I = eVar.f84156c;
            View view = (View) eVar.f84157d.invoke();
            rVar.H = new WeakReference(view);
            view.post(new Runnable() { // from class: in.swiggy.android.widget.clustercard.itemwidget.p
                @Override // java.lang.Runnable
                public final void run() {
                    rVar.s1(ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind.AWARENESS, null);
                }
            });
        }
        return Unit.f87273a;
    }
}
