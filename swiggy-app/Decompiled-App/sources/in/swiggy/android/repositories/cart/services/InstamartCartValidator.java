package in.swiggy.android.repositories.cart.services;

import in.swiggy.android.repositories.cart.interfaces.ICartValidator$CartValidationFailType;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuDimensions;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuStoreDetails;
import in.swiggy.android.tejas.im.feature.listing.model.MartMenuVariation;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.InstamartItemDimension;
import in.swiggy.android.tejas.im.feature.model.localinstamartitem.LocalInstamartItem;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001eR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006 "}, d2 = {"Lin/swiggy/android/repositories/cart/services/InstamartCartValidator;", "", "Lin/swiggy/android/repositories/cart/impl/b;", "cart", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "storeDetails", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "item", "Lkotlin/Function0;", "", "onSuccess", "Lkotlin/Function1;", "Lin/swiggy/android/repositories/cart/interfaces/ICartValidator$CartValidationFailType;", "onFailed", "<init>", "(Lin/swiggy/android/repositories/cart/impl/b;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "isCartVolumeExceeding", "()Z", "isCartWeightExceeding", "isCartLevelQuantityExceeding", "isItemLevelQuantityExceeding", "", "getVolume", "(Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;)I", "validate", "()V", "Lin/swiggy/android/repositories/cart/impl/b;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuStoreDetails;", "Lin/swiggy/android/tejas/im/feature/listing/model/MartMenuVariation;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class InstamartCartValidator {

    @NotNull
    private final in.swiggy.android.repositories.cart.impl.b cart;

    @NotNull
    private final MartMenuVariation item;

    @NotNull
    private final Function1<ICartValidator$CartValidationFailType, Unit> onFailed;

    @NotNull
    private final Function0<Unit> onSuccess;

    @NotNull
    private final MartMenuStoreDetails storeDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public InstamartCartValidator(@NotNull in.swiggy.android.repositories.cart.impl.b bVar, @NotNull MartMenuStoreDetails martMenuStoreDetails, @NotNull MartMenuVariation martMenuVariation, @NotNull Function0<Unit> function0, @NotNull Function1<? super ICartValidator$CartValidationFailType, Unit> function1) {
        bVar.getClass();
        martMenuStoreDetails.getClass();
        martMenuVariation.getClass();
        function0.getClass();
        function1.getClass();
        this.cart = bVar;
        this.storeDetails = martMenuStoreDetails;
        this.item = martMenuVariation;
        this.onSuccess = function0;
        this.onFailed = function1;
    }

    private final int getVolume(MartMenuVariation item) {
        MartMenuDimensions dimensions = item.getDimensions();
        int lengthInCm = dimensions.getLengthInCm() * dimensions.getWidthInCm() * dimensions.getHeightInCm();
        if (lengthInCm != 0) {
            return lengthInCm;
        }
        return item.getDimensions().getVolumeInCc() != 0 ? item.getDimensions().getVolumeInCc() : item.getWeightInGrams() * 2;
    }

    private final boolean isCartLevelQuantityExceeding() {
        return ((long) (this.cart.f62766c + 1)) > this.storeDetails.getMaxAllowedItemsInCart();
    }

    private final boolean isCartVolumeExceeding() {
        int iIntValue;
        Integer volumeInCc;
        Collection<LocalInstamartItem> collectionValues = this.cart.f62765a.values();
        collectionValues.getClass();
        int i2 = 0;
        for (LocalInstamartItem localInstamartItem : collectionValues) {
            localInstamartItem.getClass();
            InstamartItemDimension dimensions = localInstamartItem.getVariation().getDimensions();
            if (dimensions != null) {
                Integer widthInCm = dimensions.getWidthInCm();
                int iIntValue2 = widthInCm != null ? widthInCm.intValue() : 0;
                Integer heightInCm = dimensions.getHeightInCm();
                int iIntValue3 = iIntValue2 * (heightInCm != null ? heightInCm.intValue() : 0);
                Integer lengthInCm = dimensions.getLengthInCm();
                iIntValue = iIntValue3 * (lengthInCm != null ? lengthInCm.intValue() : 0);
            } else {
                iIntValue = 0;
            }
            InstamartItemDimension dimensions2 = localInstamartItem.getVariation().getDimensions();
            int iIntValue4 = (dimensions2 == null || (volumeInCc = dimensions2.getVolumeInCc()) == null) ? 0 : volumeInCc.intValue();
            int quantity = localInstamartItem.getQuantity();
            if (iIntValue == 0) {
                if (iIntValue4 != 0) {
                    iIntValue = iIntValue4;
                } else {
                    Integer weightInGrams = localInstamartItem.getVariation().getWeightInGrams();
                    iIntValue = (weightInGrams != null ? weightInGrams.intValue() : 0) * 2;
                }
            }
            i2 += quantity * iIntValue;
        }
        return ((long) (i2 + getVolume(this.item))) > this.storeDetails.getMaxAllowedCartVolumeInCc();
    }

    private final boolean isCartWeightExceeding() {
        Collection<LocalInstamartItem> collectionValues = this.cart.f62765a.values();
        collectionValues.getClass();
        int quantity = 0;
        for (LocalInstamartItem localInstamartItem : collectionValues) {
            Integer weightInGrams = localInstamartItem.getVariation().getWeightInGrams();
            quantity += localInstamartItem.getQuantity() * (weightInGrams != null ? weightInGrams.intValue() : 0);
        }
        return ((long) (this.item.getWeightInGrams() + quantity)) > this.storeDetails.getMaxAllowedWeightInGrams();
    }

    private final boolean isItemLevelQuantityExceeding() {
        in.swiggy.android.repositories.cart.impl.b bVar = this.cart;
        MartMenuVariation martMenuVariation = this.item;
        bVar.getClass();
        martMenuVariation.getClass();
        return (bVar.f62765a.containsKey(martMenuVariation.getId()) ? ((LocalInstamartItem) p0.d(bVar.f62765a, martMenuVariation.getId())).getQuantity() : 0) + 1 > this.item.getCartAllowedQuantity().getTotal();
    }

    public void validate() {
        Function1<ICartValidator$CartValidationFailType, Unit> function1 = this.onFailed;
        if (isItemLevelQuantityExceeding()) {
            function1.invoke(ICartValidator$CartValidationFailType.ITEM_LEVEL_QUANTITY_EXCEEDED);
            return;
        }
        if (isCartLevelQuantityExceeding()) {
            function1.invoke(ICartValidator$CartValidationFailType.CART_LEVEL_QUANTITY_EXCEEDED);
            return;
        }
        if (isCartWeightExceeding()) {
            function1.invoke(ICartValidator$CartValidationFailType.CART_WEIGHT_EXCEEDED);
        } else if (isCartVolumeExceeding()) {
            function1.invoke(ICartValidator$CartValidationFailType.CART_VOLUME_EXCEEDED);
        } else {
            this.onSuccess.invoke();
        }
    }
}
