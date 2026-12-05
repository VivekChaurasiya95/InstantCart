package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import com.swiggy.presentation.dinersone.v1.DealDateInfo;
import in.swiggy.android.tejas.commons.feature.dineout.deals.model.DealDateInfoDisplayType;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/DealDateInfoDisplayTypeTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;", "Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoDisplayType;", "<init>", "()V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/DealDateInfo$DisplayType;)Lin/swiggy/android/tejas/commons/feature/dineout/deals/model/DealDateInfoDisplayType;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DealDateInfoDisplayTypeTransformer implements c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public DealDateInfoDisplayType transform(@NotNull DealDateInfo.DisplayType t) {
        t.getClass();
        return Intrinsics.e(t, DealDateInfo.DisplayType.DISPLAY_TYPE_MONTH.INSTANCE) ? DealDateInfoDisplayType.DISPLAY_TYPE_MONTH : DealDateInfoDisplayType.DISPLAY_TYPE_INVALID;
    }
}
