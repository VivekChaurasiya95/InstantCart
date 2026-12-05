package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o1 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74253a;
    public final /* synthetic */ q1 b;

    public /* synthetic */ o1(q1 q1Var, int i2) {
        this.f74253a = i2;
        this.b = q1Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f74253a;
        q1 q1Var = this.b;
        switch (i2) {
            case 0:
                View view = (View) obj;
                view.getClass();
                q1Var.k1(view);
                break;
            case 1:
                q1Var.X = (in.swiggy.dls.im.componentkit.items.z) obj;
                break;
            default:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                View viewA = toolTipTargetData.a();
                if (viewA != null) {
                    BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                    in.swiggy.android.instamart_tooltip_kit.u.a(viewA);
                }
                Function1 function1 = q1Var.P;
                if (function1 != null) {
                    function1.invoke(new in.swiggy.android.widget.instamart.item.kit.e(toolTipTargetData));
                }
                break;
        }
        return Unit.f87273a;
    }
}
