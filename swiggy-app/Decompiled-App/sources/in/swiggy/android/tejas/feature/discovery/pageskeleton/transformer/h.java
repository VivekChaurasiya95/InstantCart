package in.swiggy.android.tejas.feature.discovery.pageskeleton.transformer;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.BottomBar;
import com.swiggy.gandalf.widgets.v2.ContextTriggerWidgetGroup;
import com.swiggy.gandalf.widgets.v2.SearchBar;
import com.swiggy.presentation.food.v2.ShimmerCommsWidget;
import java.util.List;
import kotlin.collections.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final c bottomBarTransformer;

    @NotNull
    private final f groupedContextualTriggerTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.listing.searchbar.transformer.a searchBarEntityTransformer;

    @NotNull
    private final in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a shimmerCommsConfigTransformer;

    public h(c cVar, in.swiggy.android.tejas.feature.listing.searchbar.transformer.a aVar, f fVar, in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a aVar2) {
        this.bottomBarTransformer = cVar;
        this.searchBarEntityTransformer = aVar;
        this.groupedContextualTriggerTransformer = fVar;
        this.shimmerCommsConfigTransformer = aVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List transform(AnyMessage anyMessage) {
        anyMessage.getClass();
        ProtoAdapter<BottomBar> protoAdapter = BottomBar.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter) != null) {
            return this.bottomBarTransformer.transform((BottomBar) anyMessage.unpack(protoAdapter));
        }
        ProtoAdapter<SearchBar> protoAdapter2 = SearchBar.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter2) != null) {
            return z.c(this.searchBarEntityTransformer.transform((SearchBar) anyMessage.unpack(protoAdapter2)));
        }
        ProtoAdapter<ContextTriggerWidgetGroup> protoAdapter3 = ContextTriggerWidgetGroup.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter3) != null) {
            return z.c(this.groupedContextualTriggerTransformer.transform((ContextTriggerWidgetGroup) anyMessage.unpack(protoAdapter3)));
        }
        ProtoAdapter<ShimmerCommsWidget> protoAdapter4 = ShimmerCommsWidget.ADAPTER;
        if (anyMessage.unpackOrNull(protoAdapter4) == null) {
            return null;
        }
        in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a aVar = this.shimmerCommsConfigTransformer;
        ShimmerCommsWidget shimmerCommsWidget = (ShimmerCommsWidget) anyMessage.unpack(protoAdapter4);
        aVar.getClass();
        return z.c(in.swiggy.android.tejas.feature.home.transformers.discovery.configs.shimmer.a.a(shimmerCommsWidget));
    }
}
