package in.swiggy.android.tejas.im.reels.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.ReelsCollectionCard;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.analytics.a;
import in.swiggy.android.tejas.im.reels.models.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/reels/transformers/ImReelsCollectionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ReelsCollectionCard;", "Lin/swiggy/android/tejas/im/reels/models/b;", "Lcom/swiggy/im/v1/ReelsCollectionCard$VideoItem;", "Lin/swiggy/android/tejas/im/analytics/a;", "imReelsVideoItemTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/ReelsCollectionCard;)Lin/swiggy/android/tejas/im/reels/models/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ImReelsCollectionTransformer implements c {

    @NotNull
    private final c imReelsVideoItemTransformer;

    @NotNull
    private final c itemStyleTransformer;

    public ImReelsCollectionTransformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.imReelsVideoItemTransformer = cVar;
        this.itemStyleTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public b transform(@NotNull ReelsCollectionCard t) {
        t.getClass();
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle item_style = t.getItem_style();
        if (item_style == null) {
            item_style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(item_style);
        if (itemStyle == null) {
            return null;
        }
        List<ReelsCollectionCard.VideoItem> video_items = t.getVideo_items();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = video_items.iterator();
        while (it.hasNext()) {
            a aVar = (a) this.imReelsVideoItemTransformer.transform((ReelsCollectionCard.VideoItem) it.next());
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new b(arrayList, itemStyle);
    }
}
