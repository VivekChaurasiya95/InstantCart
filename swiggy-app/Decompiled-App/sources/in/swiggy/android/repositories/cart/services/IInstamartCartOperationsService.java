package in.swiggy.android.repositories.cart.services;

import in.swiggy.android.tejas.im.feature.model.cartdata.GetIMCartData;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018À\u0006\u0003"}, d2 = {"Lin/swiggy/android/repositories/cart/services/IInstamartCartOperationsService;", "", "", "clearInstamartCart", "()V", "saveInstamartCart", "Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "getInstamartCart", "()Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "", "getInstamartCartStoreId", "()Ljava/lang/String;", "", "isInstamartCartEmpty", "()Z", "Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;", "data", "addInstamartCartData", "(Lin/swiggy/android/tejas/im/feature/model/cartdata/GetIMCartData;)V", "Lin/swiggy/android/repositories/cart/interfaces/e;", "listener", "setInstamartCartChangedListener", "(Lin/swiggy/android/repositories/cart/interfaces/e;)V", "removeInstamartCartChangedListener", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public interface IInstamartCartOperationsService {
    void addInstamartCartData(GetIMCartData data);

    void clearInstamartCart();

    @NotNull
    in.swiggy.android.repositories.cart.interfaces.cart.c getInstamartCart();

    @NotNull
    String getInstamartCartStoreId();

    boolean isInstamartCartEmpty();

    void removeInstamartCartChangedListener(@NotNull in.swiggy.android.repositories.cart.interfaces.e listener);

    void saveInstamartCart();

    void setInstamartCartChangedListener(@NotNull in.swiggy.android.repositories.cart.interfaces.e listener);
}
