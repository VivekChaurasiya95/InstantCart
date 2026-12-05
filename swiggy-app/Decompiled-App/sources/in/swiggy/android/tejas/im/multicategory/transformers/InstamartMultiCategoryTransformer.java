package in.swiggy.android.tejas.im.multicategory.transformers;

import com.swiggy.gandalf.widgets.v2.ImageInfoLayoutCard;
import com.swiggy.im.v1.MultiCategoryCard;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.tejas.commons.listing.grid.model.ItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.im.analytics.MultiCategoryItemViewType;
import in.swiggy.android.tejas.im.multicategory.models.b;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001BE\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0012R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/im/multicategory/transformers/InstamartMultiCategoryTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/MultiCategoryCard;", "Lin/swiggy/android/tejas/im/multicategory/models/b;", "Lcom/swiggy/im/v1/MultiCategoryCard$Entity;", "Lin/swiggy/android/tejas/im/analytics/b;", "imProductTransformer", "Lcom/swiggy/gandalf/widgets/v2/ImageInfoLayoutCard$ItemStyle;", "Lin/swiggy/android/tejas/commons/listing/grid/model/ItemStyle;", "itemStyleTransformer", "Lcom/swiggy/im/v1/MultiCategoryCard$ViewType;", "Lin/swiggy/android/tejas/im/analytics/MultiCategoryItemViewType;", "itemWidgetTypeTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/im/v1/MultiCategoryCard;)Lin/swiggy/android/tejas/im/multicategory/models/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartMultiCategoryTransformer implements c {

    @NotNull
    private final c imProductTransformer;

    @NotNull
    private final c itemStyleTransformer;

    @NotNull
    private final c itemWidgetTypeTransformer;

    public InstamartMultiCategoryTransformer(@NotNull c cVar, @NotNull c cVar2, @NotNull c cVar3) {
        j4.u(cVar, cVar2, cVar3);
        this.imProductTransformer = cVar;
        this.itemStyleTransformer = cVar2;
        this.itemWidgetTypeTransformer = cVar3;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public b transform(@NotNull MultiCategoryCard t) {
        t.getClass();
        if (t.equals(new MultiCategoryCard(null, null, null, null, null, 31, null))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = t.getEntities().iterator();
        while (it.hasNext()) {
            in.swiggy.android.tejas.im.analytics.b bVar = (in.swiggy.android.tejas.im.analytics.b) this.imProductTransformer.transform((MultiCategoryCard.Entity) it.next());
            if (bVar != null) {
                arrayList.add(bVar);
            }
        }
        c cVar = this.itemStyleTransformer;
        ImageInfoLayoutCard.ItemStyle style = t.getStyle();
        if (style == null) {
            style = new ImageInfoLayoutCard.ItemStyle(null, null, null, 7, null);
        }
        ItemStyle itemStyle = (ItemStyle) cVar.transform(style);
        MultiCategoryItemViewType multiCategoryItemViewType = (MultiCategoryItemViewType) this.itemWidgetTypeTransformer.transform(t.getView());
        if (multiCategoryItemViewType == null) {
            multiCategoryItemViewType = MultiCategoryItemViewType.VIEW_TYPE_INVALID;
        }
        return new b(multiCategoryItemViewType, arrayList, itemStyle);
    }
}
