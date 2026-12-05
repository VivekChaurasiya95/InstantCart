package in.swiggy.android.tejas.feature.listing.instamart.transformers;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.swiggy.gandalf.widgets.v2.CartAllowedQuantity;
import com.swiggy.gandalf.widgets.v2.Dimensions;
import com.swiggy.gandalf.widgets.v2.Inventory;
import com.swiggy.gandalf.widgets.v2.ItemVariation;
import com.swiggy.gandalf.widgets.v2.Meta;
import com.swiggy.gandalf.widgets.v2.Price;
import com.swiggy.gandalf.widgets.v2.SkuSlotInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuCartAllowedQuantity;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuDimensions;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuInventory;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuMeta;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuPrice;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuSkuSlotInfo;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.EmptyList;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final a cartAllowedQuantityTransformer;

    @NotNull
    private final b dimensionsTransformer;

    @NotNull
    private final c inventoryTransformer;

    @NotNull
    private final e metaTransformer;

    @NotNull
    private final g priceTransformer;

    @NotNull
    private final h skuSlotInfoTransformer;

    public k(g gVar, e eVar, a aVar, b bVar, c cVar, h hVar) {
        this.priceTransformer = gVar;
        this.metaTransformer = eVar;
        this.cartAllowedQuantityTransformer = aVar;
        this.dimensionsTransformer = bVar;
        this.inventoryTransformer = cVar;
        this.skuSlotInfoTransformer = hVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final MartMenuVariation transform(ItemVariation itemVariation) {
        itemVariation.getClass();
        g gVar = this.priceTransformer;
        Price price = itemVariation.getPrice();
        if (price == null) {
            price = new Price(0, null, 0, 0, null, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE, null, 511, null);
        }
        MartMenuPrice martMenuPriceTransform = gVar.transform(price);
        e eVar = this.metaTransformer;
        Meta meta = itemVariation.getMeta();
        if (meta == null) {
            meta = new Meta(null, null, null, null, 15, null);
        }
        eVar.getClass();
        MartMenuMeta martMenuMeta = new MartMenuMeta(meta.getShort_description(), meta.getLong_description(), meta.getDisclaimer());
        a aVar = this.cartAllowedQuantityTransformer;
        CartAllowedQuantity cart_allowed_quantity = itemVariation.getCart_allowed_quantity();
        if (cart_allowed_quantity == null) {
            cart_allowed_quantity = new CartAllowedQuantity(0, null, null, 7, null);
        }
        aVar.getClass();
        MartMenuCartAllowedQuantity martMenuCartAllowedQuantity = new MartMenuCartAllowedQuantity(cart_allowed_quantity.getTotal(), cart_allowed_quantity.getMessage());
        b bVar = this.dimensionsTransformer;
        Dimensions dimensions = itemVariation.getDimensions();
        if (dimensions == null) {
            dimensions = new Dimensions(0, 0, 0, 0, null, 31, null);
        }
        bVar.getClass();
        MartMenuDimensions martMenuDimensions = new MartMenuDimensions(dimensions.getLength_in_cm(), dimensions.getWidth_in_cm(), dimensions.getHeight_in_cm(), dimensions.getVolume_in_cc());
        c cVar = this.inventoryTransformer;
        Inventory inventory = itemVariation.getInventory();
        if (inventory == null) {
            inventory = new Inventory(0, 0, false, null, null, 31, null);
        }
        cVar.getClass();
        MartMenuInventory martMenuInventory = new MartMenuInventory(inventory.getTotal(), inventory.getRemaining(), inventory.getMessage(), inventory.getIn_stock());
        h hVar = this.skuSlotInfoTransformer;
        SkuSlotInfo sku_slot_info = itemVariation.getSku_slot_info();
        if (sku_slot_info == null) {
            sku_slot_info = new SkuSlotInfo(false, null, null, 7, null);
        }
        hVar.getClass();
        MartMenuSkuSlotInfo martMenuSkuSlotInfo = new MartMenuSkuSlotInfo(sku_slot_info.getIs_avail(), sku_slot_info.getMessage());
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = itemVariation.getImages().iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        String id = itemVariation.getId();
        String spin = itemVariation.getSpin();
        String display_name = itemVariation.getDisplay_name();
        int weight_in_grams = itemVariation.getWeight_in_grams();
        int volumetric_weight = itemVariation.getVolumetric_weight();
        int max_allowed_quantity = itemVariation.getMax_allowed_quantity();
        String quantity = itemVariation.getQuantity();
        String sub_category_type = itemVariation.getSub_category_type();
        EmptyList emptyList = EmptyList.f87280a;
        return new MartMenuVariation(id, spin, display_name, weight_in_grams, volumetric_weight, max_allowed_quantity, quantity, arrayList, sub_category_type, martMenuPriceTransform, martMenuMeta, martMenuDimensions, martMenuInventory, martMenuCartAllowedQuantity, martMenuSkuSlotInfo, emptyList, emptyList);
    }
}
