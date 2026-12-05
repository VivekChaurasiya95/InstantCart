package in.swiggy.android.tejas.dinersone.feature.dineout.widgets.transformers;

import com.swiggy.presentation.food.v2.Sku;
import com.swiggy.presentation.food.v2.SkuCollections;
import com.swiggy.presentation.food.v2.Style;
import com.swiggy.presentation.food.v2.VendorInfo;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.GridSkuCollectionsSection;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.SkuData;
import in.swiggy.android.tejas.commons.listing.grid.model.FavouriteItemStyle;
import in.swiggy.android.tejas.commons.transformers.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B-\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0001\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0011R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0012¨\u0006\u0013"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/GridSkuCollectionsSectionTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/SkuCollections;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GridSkuCollectionsSection;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuTransformer;", "skuTransformer", "Lcom/swiggy/presentation/food/v2/Style;", "Lin/swiggy/android/tejas/commons/listing/grid/model/FavouriteItemStyle;", "styleTransformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;", "vendorInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/SkuCollections;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/GridSkuCollectionsSection;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/SkuTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/widgets/transformers/VendorInfoTransformer;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class GridSkuCollectionsSectionTransformer implements c {

    @NotNull
    private final SkuTransformer skuTransformer;

    @NotNull
    private final c styleTransformer;

    @NotNull
    private final VendorInfoTransformer vendorInfoTransformer;

    public GridSkuCollectionsSectionTransformer(@NotNull SkuTransformer skuTransformer, @NotNull c cVar, @NotNull VendorInfoTransformer vendorInfoTransformer) {
        skuTransformer.getClass();
        cVar.getClass();
        vendorInfoTransformer.getClass();
        this.skuTransformer = skuTransformer;
        this.styleTransformer = cVar;
        this.vendorInfoTransformer = vendorInfoTransformer;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public GridSkuCollectionsSection transform(@NotNull SkuCollections t) {
        t.getClass();
        if (Intrinsics.e(t, new SkuCollections(null, null, null, null, 15, null))) {
            return null;
        }
        List<Sku> skus = t.getSkus();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = skus.iterator();
        while (it.hasNext()) {
            SkuData skuDataTransform = this.skuTransformer.transform((Sku) it.next());
            if (skuDataTransform != null) {
                arrayList.add(skuDataTransform);
            }
        }
        c cVar = this.styleTransformer;
        Style style = t.getStyle();
        if (style == null) {
            style = new Style(null, null, null, false, null, null, null, null, 255, null);
        }
        FavouriteItemStyle favouriteItemStyle = (FavouriteItemStyle) cVar.transform(style);
        VendorInfoTransformer vendorInfoTransformer = this.vendorInfoTransformer;
        VendorInfo vendor_info = t.getVendor_info();
        if (vendor_info == null) {
            vendor_info = new VendorInfo(null, null, null, null, null, null, null, null, null, 511, null);
        }
        return new GridSkuCollectionsSection(arrayList, favouriteItemStyle, vendorInfoTransformer.transform(vendor_info));
    }
}
