package in.swiggy.android.widget.item.meals;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.swiggy.android.dw.renderer.view.utils.analytics.m;
import in.swiggy.android.instamart_tooltip_kit.FinalPriceTooltipConfig;
import in.swiggy.android.instamart_tooltip_kit.k;
import in.swiggy.android.instamart_tooltip_kit.u;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.mndutils.datamodel.ToolTipType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.dls.im.componentkit.items.tooltip.CKToolTipType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MealItemViewModelFactory$create$2 extends FunctionReferenceImpl implements Function1<com.swiggy.android.dw.renderer.view.utils.analytics.a, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.swiggy.android.dw.renderer.view.utils.analytics.a aVar = (com.swiggy.android.dw.renderer.view.utils.analytics.a) obj;
        aVar.getClass();
        k kVar = (k) this.receiver;
        kVar.getClass();
        if (aVar instanceof m) {
            m mVar = (m) aVar;
            View view = (View) mVar.b.get();
            if (view != null) {
                String str = mVar.f25806a;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = u.f54442a;
                if (u.b(CKToolTipType.FINAL_PRICE)) {
                    ToolTipType toolTipType = ToolTipType.FINAL_PRICE;
                    if (str == null) {
                        str = "";
                    }
                    FinalPriceTooltipConfig finalPriceTooltipConfig = kVar.f54367d;
                    AnalyticsData analyticsData = new AnalyticsData(kVar.f54365a, "-", "-", "impression-filter-tooltip", "click-filter-tooltip", null, null, null, 224, null);
                    toolTipType.getClass();
                    ToolTipTargetData toolTipTargetData = new ToolTipTargetData(toolTipType, str, "", finalPriceTooltipConfig, null, null, analyticsData, null, false, 256);
                    toolTipTargetData.e(view);
                    ToolTipTargetData toolTipTargetDataM = u.m(z.c(toolTipTargetData), kVar.f54366c, kVar.b);
                    if (toolTipTargetDataM != null) {
                        kVar.f54368e.invoke(new in.swiggy.android.instamart_tooltip_kit.g(toolTipTargetDataM));
                    } else {
                        toolTipTargetDataM = null;
                    }
                    kVar.f54370g = toolTipTargetDataM;
                }
            }
        }
        return Unit.f87273a;
    }
}
