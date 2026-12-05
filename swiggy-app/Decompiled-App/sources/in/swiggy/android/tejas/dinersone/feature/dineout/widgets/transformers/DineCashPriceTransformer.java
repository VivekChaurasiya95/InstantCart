package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.presentation.food.v2.Deal;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.DineCashPrice;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/DineCashPriceTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/Deal$DineCashPrice;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/DineCashPrice;", "Lin/swiggy/android/tejas/commons/transformers/g;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class DineCashPriceTransformer implements c {

    @NotNull
    private final g textInfoV2Transformer;

    public DineCashPriceTransformer(@NotNull g gVar) {
        gVar.getClass();
        this.textInfoV2Transformer = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public DineCashPrice transform(@NotNull Deal.DineCashPrice t) {
        t.getClass();
        if (Intrinsics.e(t, new Deal.DineCashPrice(0 == true ? 1 : 0, null, null, null, 15, null))) {
            return null;
        }
        Deal.Price price = t.getPrice();
        Integer numValueOf = price != null ? Integer.valueOf(price.getMrp()) : null;
        Deal.Price price2 = t.getPrice();
        Integer numValueOf2 = price2 != null ? Integer.valueOf(price2.getOffer_price()) : null;
        g gVar = this.textInfoV2Transformer;
        TextInfo text = t.getText();
        if (text == null) {
            text = new TextInfo(null, null, null, false, null, null, null, 127, null);
        }
        return new DineCashPrice(numValueOf, numValueOf2, gVar.transform(text), t.getIcon());
    }
}
