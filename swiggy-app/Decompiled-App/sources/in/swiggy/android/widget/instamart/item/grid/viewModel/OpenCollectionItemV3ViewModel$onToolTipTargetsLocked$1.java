package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OpenCollectionItemV3ViewModel$onToolTipTargetsLocked$1 extends FunctionReferenceImpl implements Function1<in.swiggy.dls.im.componentkit.items.tooltip.e, ToolTipTargetData> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.dls.im.componentkit.items.tooltip.e eVar = (in.swiggy.dls.im.componentkit.items.tooltip.e) obj;
        eVar.getClass();
        h1 h1Var = (h1) this.receiver;
        h1Var.getClass();
        CKToolTipType cKToolTipType = eVar.f84155a;
        ToolTipTargetData toolTipTargetData = new ToolTipTargetData(in.swiggy.android.widget.instamart.grid.di.a.C(cKToolTipType), h1Var.d2.getUniqueItemId(), h1Var.U1(cKToolTipType), ((in.swiggy.android.instamart_tooltip_kit.m) h1Var.W1.getF87262a()).a(cKToolTipType, eVar.b), null, null, h1Var.T1(cKToolTipType), h1Var.Z1(), false, 304);
        toolTipTargetData.e((View) eVar.f84157d.invoke());
        return toolTipTargetData;
    }
}
