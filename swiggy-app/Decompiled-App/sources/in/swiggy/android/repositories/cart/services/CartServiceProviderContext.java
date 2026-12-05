package in.swiggy.android.repositories.cart.services;

import androidx.camera.camera2.internal.l;
import com.amazon.identity.auth.device.authorization.AuthorizationResponseParser;
import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lin/swiggy/android/repositories/cart/services/CartServiceProviderContext;", "", DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, "", AuthorizationResponseParser.SCOPE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "Lin/swiggy/android/repositories/cart/services/MroCartScope;", "(Ljava/lang/String;Lin/swiggy/android/repositories/cart/services/MroCartScope;)V", "getRestaurantId", "()Ljava/lang/String;", "getScope", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class CartServiceProviderContext {

    @NotNull
    private final String restaurantId;

    @NotNull
    private final String scope;

    public CartServiceProviderContext(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.restaurantId = str;
        this.scope = str2;
    }

    public static /* synthetic */ CartServiceProviderContext copy$default(CartServiceProviderContext cartServiceProviderContext, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = cartServiceProviderContext.restaurantId;
        }
        if ((i2 & 2) != 0) {
            str2 = cartServiceProviderContext.scope;
        }
        return cartServiceProviderContext.copy(str, str2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    public final CartServiceProviderContext copy(@NotNull String restaurantId, @NotNull String scope) {
        restaurantId.getClass();
        scope.getClass();
        return new CartServiceProviderContext(restaurantId, scope);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CartServiceProviderContext)) {
            return false;
        }
        CartServiceProviderContext cartServiceProviderContext = (CartServiceProviderContext) other;
        return Intrinsics.e(this.restaurantId, cartServiceProviderContext.restaurantId) && Intrinsics.e(this.scope, cartServiceProviderContext.scope);
    }

    @NotNull
    public final String getRestaurantId() {
        return this.restaurantId;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    public int hashCode() {
        return this.scope.hashCode() + (this.restaurantId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return l.q("CartServiceProviderContext(restaurantId=", this.restaurantId, ", scope=", this.scope, ")");
    }

    public /* synthetic */ CartServiceProviderContext(String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? CartServiceProviderModelsKt.DEFAULT_MRO_CART_SCOPE : str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CartServiceProviderContext(@NotNull String str, @NotNull MroCartScope mroCartScope) {
        this(str, mroCartScope.getScopeValue());
        str.getClass();
        mroCartScope.getClass();
    }
}
