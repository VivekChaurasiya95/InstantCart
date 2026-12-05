package in.swiggy.android.widget_item_dinersone_restaurant;

import androidx.databinding.ObservableField;
import in.swiggy.android.commonsui.view.video.LifeCycleVideoViewConstants;
import in.swiggy.android.mndutils.datamodel.ToolTipTargetData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class k implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f79309a;
    public final /* synthetic */ m b;

    public /* synthetic */ k(m mVar, int i2) {
        this.f79309a = i2;
        this.b = mVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f79309a;
        m mVar = this.b;
        switch (i2) {
            case 0:
                ToolTipTargetData toolTipTargetData = (ToolTipTargetData) obj;
                toolTipTargetData.getClass();
                Function1 function1 = mVar.c1;
                if (function1 != null) {
                    function1.invoke(toolTipTargetData);
                }
                break;
            default:
                if (((Boolean) obj).booleanValue()) {
                    int i3 = mVar.Q;
                    ObservableField observableField = mVar.z;
                    if (i3 == 100) {
                        observableField.f(LifeCycleVideoViewConstants.ON_APPEARED);
                    } else {
                        observableField.f(LifeCycleVideoViewConstants.ON_DISAPPEARED);
                    }
                } else {
                    mVar.c();
                }
                break;
        }
        return Unit.f87273a;
    }
}
