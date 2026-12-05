package in.swiggy.android.repositories.cart.services;

import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0005R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lin/swiggy/android/repositories/cart/services/IMCartIOService;", "Lin/swiggy/android/repositories/cart/c;", "Lin/swiggy/android/repositories/saveablecontexts/a;", "persistentContextService", "<init>", "(Lin/swiggy/android/repositories/saveablecontexts/a;)V", "Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "getIMCart", "()Lin/swiggy/android/repositories/cart/interfaces/cart/c;", "", "saveIMCart", "()V", "wipeIMCart", "Lin/swiggy/android/repositories/saveablecontexts/a;", "getPersistentContextService", "()Lin/swiggy/android/repositories/saveablecontexts/a;", "setPersistentContextService", "", "instamartCartFileName", "Ljava/lang/String;", "Lin/swiggy/android/repositories/cart/impl/b;", "instamartCart", "Lin/swiggy/android/repositories/cart/impl/b;", "getInstamartCart", "()Lin/swiggy/android/repositories/cart/impl/b;", "setInstamartCart", "(Lin/swiggy/android/repositories/cart/impl/b;)V", "repositories"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class IMCartIOService implements in.swiggy.android.repositories.cart.c {
    private in.swiggy.android.repositories.cart.impl.b instamartCart;

    @NotNull
    private final String instamartCartFileName;

    @NotNull
    private in.swiggy.android.repositories.saveablecontexts.a persistentContextService;

    public IMCartIOService(@NotNull in.swiggy.android.repositories.saveablecontexts.a aVar) {
        aVar.getClass();
        this.persistentContextService = aVar;
        this.instamartCartFileName = "instamart_cart";
    }

    @Override // in.swiggy.android.repositories.cart.c
    public in.swiggy.android.repositories.cart.interfaces.cart.c getIMCart() {
        in.swiggy.android.repositories.cart.impl.b bVar = (in.swiggy.android.repositories.cart.impl.b) ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).h(in.swiggy.android.repositories.cart.impl.b.class, this.instamartCartFileName);
        this.instamartCart = bVar;
        if (bVar == null) {
            this.instamartCart = new in.swiggy.android.repositories.cart.impl.b();
        }
        return this.instamartCart;
    }

    public final in.swiggy.android.repositories.cart.impl.b getInstamartCart() {
        return this.instamartCart;
    }

    @NotNull
    public final in.swiggy.android.repositories.saveablecontexts.a getPersistentContextService() {
        return this.persistentContextService;
    }

    @Override // in.swiggy.android.repositories.cart.c
    public void saveIMCart() {
        in.swiggy.android.repositories.saveablecontexts.a aVar = this.persistentContextService;
        in.swiggy.android.repositories.saveablecontexts.c cVar = (in.swiggy.android.repositories.saveablecontexts.c) aVar;
        cVar.i(this.instamartCart, this.instamartCartFileName);
    }

    public final void setInstamartCart(in.swiggy.android.repositories.cart.impl.b bVar) {
        this.instamartCart = bVar;
    }

    public final void setPersistentContextService(@NotNull in.swiggy.android.repositories.saveablecontexts.a aVar) {
        aVar.getClass();
        this.persistentContextService = aVar;
    }

    @Override // in.swiggy.android.repositories.cart.c
    public void wipeIMCart() {
        ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(this.instamartCartFileName);
    }
}
