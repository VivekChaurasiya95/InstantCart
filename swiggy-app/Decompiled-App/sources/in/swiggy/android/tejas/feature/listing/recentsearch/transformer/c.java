package in.swiggy.android.tejas.feature.listing.recentsearch.transformer;

import com.squareup.wire.AnyMessage;
import com.squareup.wire.ProtoAdapter;
import com.swiggy.gandalf.widgets.v2.RecentSearches;
import com.swiggy.gandalf.widgets.v2.RecentSearchesItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c recentSearchItemTransformer;

    public c(a aVar) {
        this.recentSearchItemTransformer = aVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        in.swiggy.android.tejas.feature.listing.recentsearch.model.b bVar;
        RecentSearches recentSearches = (RecentSearches) obj;
        recentSearches.getClass();
        if (Intrinsics.e(recentSearches, new RecentSearches(null, null, 0, 0, null, null, 63, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (AnyMessage anyMessage : recentSearches.getInfo()) {
            ProtoAdapter<RecentSearchesItem> protoAdapter = RecentSearchesItem.ADAPTER;
            if (anyMessage.unpackOrNull(protoAdapter) != null && (bVar = (in.swiggy.android.tejas.feature.listing.recentsearch.model.b) this.recentSearchItemTransformer.transform(anyMessage.unpack(protoAdapter))) != null) {
                arrayList.add(bVar);
            }
        }
        return new in.swiggy.android.tejas.feature.listing.recentsearch.model.a(recentSearches.getMax_items_to_display(), recentSearches.getMin_items_to_display(), recentSearches.getId(), recentSearches.getTitle(), arrayList);
    }
}
