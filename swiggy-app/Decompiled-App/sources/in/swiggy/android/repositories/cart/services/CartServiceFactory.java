package in.swiggy.android.repositories.cart.services;

import android.app.Application;
import android.content.SharedPreferences;
import defpackage.w;
import in.juspay.hyper.constants.LogCategory;
import in.juspay.hyper.constants.LogSubCategory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u0000 %2\u00020\u0001:\u0001%B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u001b\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\"R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010$¨\u0006&"}, d2 = {"Lin/swiggy/android/repositories/cart/services/CartServiceFactory;", "", "Landroid/app/Application;", "application", "Lin/swiggy/android/repositories/saveablecontexts/a;", "persistentContextService", "Lin/swiggy/koordinates/compass/core/b;", "locationContext", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lin/swiggy/android/repositories/interfaces/a;", LogSubCategory.Action.USER, "Lin/swiggy/android/repositories/cart/b;", "dineoutCartIOService", "<init>", "(Landroid/app/Application;Lin/swiggy/android/repositories/saveablecontexts/a;Lin/swiggy/koordinates/compass/core/b;Landroid/content/SharedPreferences;Lin/swiggy/android/repositories/interfaces/a;Lin/swiggy/android/repositories/cart/b;)V", "Lin/swiggy/android/repositories/cart/services/MroCartContext;", "", "toRegularCartFileName", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Ljava/lang/String;", "value", "hashForStorageKey", "(Ljava/lang/String;)Ljava/lang/String;", LogCategory.CONTEXT, "Lin/swiggy/android/repositories/cart/services/ICartService;", "createHydrated", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)Lin/swiggy/android/repositories/cart/services/ICartService;", "createEmpty", "", "wipePersistedCart", "(Lin/swiggy/android/repositories/cart/services/MroCartContext;)V", "Landroid/app/Application;", "Lin/swiggy/android/repositories/saveablecontexts/a;", "Lin/swiggy/koordinates/compass/core/b;", "Landroid/content/SharedPreferences;", "Lin/swiggy/android/repositories/interfaces/a;", "Lin/swiggy/android/repositories/cart/b;", "Companion", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class CartServiceFactory {

    @NotNull
    private static final String REGULAR_CART_FILE_PREFIX = "default_mro_cart_";

    @NotNull
    private static final String STORAGE_HASH_ALGORITHM = "SHA-256";

    @NotNull
    private static final String STORAGE_HASH_BYTE_FORMAT = "%02x";
    private static final int STORAGE_HASH_LENGTH = 16;

    @NotNull
    private static final String STORAGE_HASH_SEPARATOR = "";

    @NotNull
    private static final String STORAGE_KEY_SEPARATOR = "|";

    @NotNull
    private final Application application;

    @NotNull
    private final in.swiggy.android.repositories.cart.b dineoutCartIOService;

    @NotNull
    private final in.swiggy.koordinates.compass.core.b locationContext;

    @NotNull
    private final in.swiggy.android.repositories.saveablecontexts.a persistentContextService;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final in.swiggy.android.repositories.interfaces.a user;

    public CartServiceFactory(@NotNull Application application, @NotNull in.swiggy.android.repositories.saveablecontexts.a aVar, @NotNull in.swiggy.koordinates.compass.core.b bVar, @NotNull SharedPreferences sharedPreferences, @NotNull in.swiggy.android.repositories.interfaces.a aVar2, @NotNull in.swiggy.android.repositories.cart.b bVar2) {
        application.getClass();
        aVar.getClass();
        bVar.getClass();
        sharedPreferences.getClass();
        aVar2.getClass();
        bVar2.getClass();
        this.application = application;
        this.persistentContextService = aVar;
        this.locationContext = bVar;
        this.sharedPreferences = sharedPreferences;
        this.user = aVar2;
        this.dineoutCartIOService = bVar2;
    }

    private final String hashForStorageKey(String value) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(STORAGE_HASH_ALGORITHM);
        byte[] bytes = value.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return b0.I(16, x.E(bArrDigest, "", new Function1() { // from class: in.swiggy.android.repositories.cart.services.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CartServiceFactory.hashForStorageKey$lambda$0(((Byte) obj).byteValue());
            }
        }, 30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashForStorageKey$lambda$0(byte b) {
        return String.format(STORAGE_HASH_BYTE_FORMAT, Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
    }

    private final String toRegularCartFileName(MroCartContext mroCartContext) {
        return w.k(REGULAR_CART_FILE_PREFIX, hashForStorageKey(w.m(mroCartContext.getRestaurantId(), "|", mroCartContext.getScope())));
    }

    @NotNull
    public final ICartService createEmpty(@NotNull MroCartContext context) {
        context.getClass();
        return new CartService(new CartIOService(this.application, this.persistentContextService, this.locationContext, this.user, toRegularCartFileName(context), new in.swiggy.android.repositories.cart.data.a(), false), new IMCartIOService(this.persistentContextService), this.dineoutCartIOService, this.sharedPreferences, false);
    }

    @NotNull
    public final ICartService createHydrated(@NotNull MroCartContext context) {
        context.getClass();
        CartService cartService = new CartService(new CartIOService(this.application, this.persistentContextService, this.locationContext, this.user, toRegularCartFileName(context)), new IMCartIOService(this.persistentContextService), this.dineoutCartIOService, this.sharedPreferences);
        cartService.initializeCartIfNeeded();
        return cartService;
    }

    public final void wipePersistedCart(@NotNull MroCartContext context) {
        context.getClass();
        ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(toRegularCartFileName(context));
    }
}
