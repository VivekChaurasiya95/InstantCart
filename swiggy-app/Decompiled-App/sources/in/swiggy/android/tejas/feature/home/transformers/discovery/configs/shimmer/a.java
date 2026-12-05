package in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer;

import com.swiggy.gandalf.widgets.v2.CreativeType;
import com.swiggy.presentation.food.v2.ShimmerCommsWidget;
import in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.ShimmerCommsGroupedEntity;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements c {
    public static ShimmerCommsGroupedEntity a(ShimmerCommsWidget shimmerCommsWidget) {
        shimmerCommsWidget.getClass();
        ArrayList arrayList = new ArrayList();
        List<ShimmerCommsWidget.ShimmerComm> shimmer_comms = shimmerCommsWidget.getShimmer_comms();
        ArrayList arrayList2 = new ArrayList(b0.q(shimmer_comms, 10));
        for (ShimmerCommsWidget.ShimmerComm shimmerComm : shimmer_comms) {
            String description = shimmerComm.getDescription();
            String url = shimmerComm.getUrl();
            CreativeType url_type = shimmerComm.getUrl_type();
            arrayList2.add(new in.swiggy.android.tejas.commons.feature.discovery.pageskeleton.a(description, url, Intrinsics.e(url_type, CreativeType.CREATIVE_TYPE_IMAGE.INSTANCE) ? in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType.IMAGE : Intrinsics.e(url_type, CreativeType.CREATIVE_TYPE_LOTTE.INSTANCE) ? in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType.LOTTIE : in.swiggy.android.tejas.commons.feature.home.transformers.discovery.configs.CreativeType.INVALID));
        }
        arrayList.addAll(arrayList2);
        return new ShimmerCommsGroupedEntity(arrayList);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final /* bridge */ /* synthetic */ Object transform(Object obj) {
        return a((ShimmerCommsWidget) obj);
    }
}
