package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.BalanceSummaryWidget;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetData;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.BalanceSummaryWidgetEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/BalanceSummaryWidgetEntityTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/BalanceSummaryWidget;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetEntity;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetData;", "balanceSummaryWidgetTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/BalanceSummaryWidget;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/BalanceSummaryWidgetEntity;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class BalanceSummaryWidgetEntityTransformer implements c {

    @NotNull
    private final c balanceSummaryWidgetTransformer;

    public BalanceSummaryWidgetEntityTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.balanceSummaryWidgetTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public BalanceSummaryWidgetEntity transform(@NotNull BalanceSummaryWidget t) {
        t.getClass();
        BalanceSummaryWidgetData balanceSummaryWidgetData = (BalanceSummaryWidgetData) this.balanceSummaryWidgetTransformer.transform(t);
        if (balanceSummaryWidgetData != null) {
            return new BalanceSummaryWidgetEntity(balanceSummaryWidgetData, t.getWidget_id());
        }
        return null;
    }
}
