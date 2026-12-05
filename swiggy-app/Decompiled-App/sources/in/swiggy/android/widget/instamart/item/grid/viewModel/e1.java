package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import in.swiggy.android.tejas.feature.home.model.pageconfig.PopUpWidgetCrossButtonPosition;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class e1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74192a;
    public final /* synthetic */ h1 b;

    public /* synthetic */ e1(h1 h1Var, int i2) {
        this.f74192a = i2;
        this.b = h1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74192a;
        h1 h1Var = this.b;
        switch (i2) {
            case 0:
                View view = (View) obj;
                view.getClass();
                h1Var.k1(view);
                break;
            case 1:
                String str = (String) obj;
                str.getClass();
                h1Var.f74185k.c(kotlin.collections.p0.e(new Pair("IS_DYNAMIC_HEIGHT", Boolean.TRUE), new Pair("CROSS_BUTTON_POSITION", PopUpWidgetCrossButtonPosition.TOP_RIGHT), new Pair("SEND_GENERIC_DYNAMIC_WIDGET_EVENTS", Boolean.FALSE)), "OPEN_WEB_VIEW_HALF_CARD", str);
                break;
            default:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                View viewA = toolTipTargetData.a();
                if (viewA != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    in.swiggy.android.instamart_tooltip_kit.u.a(viewA);
                }
                Function1 function1 = h1Var.P;
                if (function1 != null) {
                    function1.invoke(new in.swiggy.android.widget.instamart.item.kit.e(toolTipTargetData));
                }
                break;
        }
        return Unit.f87273a;
    }
}
