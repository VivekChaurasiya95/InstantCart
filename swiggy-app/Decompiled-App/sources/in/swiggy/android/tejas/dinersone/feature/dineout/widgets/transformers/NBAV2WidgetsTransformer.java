package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.gandalf.widgets.v2.NBAV2Widgets;
import com.swiggy.gandalf.widgets.v2.NBAWidgetV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2Data;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.NBAWidgetV2ItemData;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/NBAV2WidgetsTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/gandalf/widgets/v2/NBAV2Widgets;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2Data;", "Lcom/swiggy/gandalf/widgets/v2/NBAWidgetV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2ItemData;", "nbaWidgetV2ItemTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/gandalf/widgets/v2/NBAV2Widgets;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/NBAWidgetV2Data;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NBAV2WidgetsTransformer implements c {

    @NotNull
    private final c nbaWidgetV2ItemTransformer;

    public NBAV2WidgetsTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.nbaWidgetV2ItemTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public NBAWidgetV2Data transform(@NotNull NBAV2Widgets t) {
        t.getClass();
        if (Intrinsics.e(t, new NBAV2Widgets(null, null, 3, null))) {
            return null;
        }
        List<NBAWidgetV2> nba_list = t.getNba_list();
        c cVar = this.nbaWidgetV2ItemTransformer;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = nba_list.iterator();
        while (it.hasNext()) {
            NBAWidgetV2ItemData nBAWidgetV2ItemData = (NBAWidgetV2ItemData) cVar.transform((NBAWidgetV2) it.next());
            if (nBAWidgetV2ItemData != null) {
                arrayList.add(nBAWidgetV2ItemData);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new NBAWidgetV2Data(arrayList);
    }
}
