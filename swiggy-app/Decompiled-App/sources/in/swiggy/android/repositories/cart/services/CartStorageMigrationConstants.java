package in.swiggy.android.repositories.cart.services;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lin/swiggy/android/repositories/cart/services/CartStorageMigrationConstants;", "", "<init>", "()V", "CART_STORAGE_MIGRATION_ENABLED", "", "CART_STORAGE_MIGRATION_ENABLED_DEFAULT", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartStorageMigrationConstants {

    @NotNull
    public static final String CART_STORAGE_MIGRATION_ENABLED = "cart_storage_migration_enabled";

    @NotNull
    public static final String CART_STORAGE_MIGRATION_ENABLED_DEFAULT = "true";

    @NotNull
    public static final CartStorageMigrationConstants INSTANCE = new CartStorageMigrationConstants();

    private CartStorageMigrationConstants() {
    }
}
