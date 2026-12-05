package in.swiggy.android.tejas.im.pdp.transformer;

import com.swiggy.im.v1.Macro;
import in.swiggy.android.tejas.commons.feature.healthhub.a;
import in.swiggy.android.tejas.commons.feature.healthhub.b;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\f¨\u0006\r"}, d2 = {"Lin/swiggy/android/tejas/im/pdp/transformer/NutrientTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/Macro;", "Lin/swiggy/android/tejas/commons/feature/healthhub/b;", "Lcom/swiggy/gandalf/widgets/v2/Analytics;", "Lin/swiggy/android/tejas/commons/listing/analytics/model/AnalyticsData;", "analyticsTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/Macro;)Lin/swiggy/android/tejas/commons/feature/healthhub/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class NutrientTransformer implements c {

    @NotNull
    private final c analyticsTransformer;

    public NutrientTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.analyticsTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public b transform(@NotNull Macro t) {
        t.getClass();
        if (t.equals(new Macro(null, null, null, 7, null)) || t.getInfos().isEmpty()) {
            return null;
        }
        List<Macro.Info> infos = t.getInfos();
        ArrayList arrayList = new ArrayList(b0.q(infos, 10));
        for (Macro.Info info : infos) {
            arrayList.add(new a(info.getName(), info.getValue_(), info.getUnit()));
        }
        Macro.Header header_ = t.getHeader_();
        String icon = header_ != null ? header_.getIcon() : null;
        if (icon == null) {
            icon = "";
        }
        Macro.Header header_2 = t.getHeader_();
        String title = header_2 != null ? header_2.getTitle() : null;
        return new b(new in.swiggy.android.tejas.commons.feature.healthhub.c(icon, title != null ? title : ""), arrayList);
    }
}
