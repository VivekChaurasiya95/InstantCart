package in.swiggy.android.tejas.im.grid.transformers;

import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.tejas.commons.instamart.grid.models.b;
import in.swiggy.android.tejas.commons.listing.grid.model.Dimension;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u001d\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/im/grid/transformers/ItemPlaceholderStyleTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;", "Lin/swiggy/android/tejas/commons/instamart/grid/models/b;", "Lcom/swiggy/gandalf/widgets/v2/Dimension;", "Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "dimensionTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;)V", "proto", "transformDimension", "(Lcom/swiggy/gandalf/widgets/v2/Dimension;)Lin/swiggy/android/tejas/commons/listing/grid/model/Dimension;", "t", "transform", "(Lcom/swiggy/im/v1/ItemCollectionCard$ItemPlaceholder;)Lin/swiggy/android/tejas/commons/instamart/grid/models/b;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class ItemPlaceholderStyleTransformer implements c {

    @NotNull
    private final c dimensionTransformer;

    public ItemPlaceholderStyleTransformer(@NotNull c cVar) {
        cVar.getClass();
        this.dimensionTransformer = cVar;
    }

    private final Dimension transformDimension(com.swiggy.gandalf.widgets.v2.Dimension proto) {
        if (proto == null || Intrinsics.e(proto.getType(), com.swiggy.gandalf.widgets.v2.Dimension.Type.TYPE_INVALID.INSTANCE)) {
            return null;
        }
        return (Dimension) this.dimensionTransformer.transform(proto);
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public b transform(@NotNull ItemCollectionCard.ItemPlaceholder t) {
        t.getClass();
        if (Intrinsics.e(t, new ItemCollectionCard.ItemPlaceholder(null, 0L, null, null, null, 31, null))) {
            return null;
        }
        String asset_id = t.getAsset_id();
        return new b(asset_id.length() > 0 ? asset_id : null, Long.valueOf(t.getCount()), transformDimension(t.getWidth()), transformDimension(t.getHeight()));
    }
}
