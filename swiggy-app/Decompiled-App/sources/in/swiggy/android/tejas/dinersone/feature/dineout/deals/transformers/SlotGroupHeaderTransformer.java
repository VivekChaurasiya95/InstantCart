package in.swiggy.android.tejas.dinersone.feature.dineout.deals.transformers;

import androidx.activity.a;
import com.swiggy.gandalf.widgets.v2.Tab;
import in.swiggy.android.tejas.commons.listing.navigation.model.TabEntity;
import in.swiggy.android.tejas.commons.listing.navigation.transformers.TabEntityTransformer;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/deals/transformers/SlotGroupHeaderTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "", "Lcom/swiggy/gandalf/widgets/v2/Tab;", "Lin/swiggy/android/tejas/commons/listing/navigation/model/TabEntity;", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "tabEntityTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;)V", "t", "transform", "(Ljava/util/List;)Ljava/util/List;", "Lin/swiggy/android/tejas/commons/listing/navigation/transformers/TabEntityTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class SlotGroupHeaderTransformer implements c {

    @NotNull
    private final TabEntityTransformer tabEntityTransformer;

    public SlotGroupHeaderTransformer(@NotNull TabEntityTransformer tabEntityTransformer) {
        tabEntityTransformer.getClass();
        this.tabEntityTransformer = tabEntityTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public List<TabEntity> transform(@NotNull List<Tab> t) {
        ArrayList arrayListS = a.s(t);
        Iterator<T> it = t.iterator();
        while (it.hasNext()) {
            arrayListS.add(this.tabEntityTransformer.transform((Tab) it.next()));
        }
        return arrayListS;
    }
}
