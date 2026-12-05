package in.swiggy.android.repositories.cart.services;

import android.content.Context;
import in.swiggy.android.commons.utils.w;
import in.swiggy.android.tejas.oldapi.models.cart.CartType;

/* JADX INFO: loaded from: classes.dex */
public class CartIOService implements in.swiggy.android.repositories.cart.a {
    private static final String DEFAULT_REGULAR_CART_FILE_NAME = "default_mro_cart";
    private final String TAG;
    private Context context;
    private final in.swiggy.android.repositories.cart.data.a initialRegularCartData;
    private final String instamartCartFileName;
    private final boolean loadRegularCartFromStorage;
    in.swiggy.koordinates.compass.core.b locationContext;
    in.swiggy.android.repositories.saveablecontexts.a persistentContextService;
    in.swiggy.android.repositories.cart.impl.a regularCart;
    private final String regularCartFileName;
    in.swiggy.android.repositories.interfaces.a user;

    /* JADX INFO: renamed from: in.swiggy.android.repositories.cart.services.CartIOService$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$in$swiggy$android$tejas$oldapi$models$cart$CartType;

        static {
            int[] iArr = new int[CartType.values().length];
            $SwitchMap$in$swiggy$android$tejas$oldapi$models$cart$CartType = iArr;
            try {
                iArr[CartType.REGULAR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public CartIOService(Context context, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2, String str, in.swiggy.android.repositories.cart.data.a aVar3, boolean z) {
        this.instamartCartFileName = "instamart_cart";
        this.TAG = "CartIOService";
        this.context = context;
        this.persistentContextService = aVar;
        this.locationContext = bVar;
        this.user = aVar2;
        this.regularCartFileName = str;
        this.initialRegularCartData = aVar3;
        this.loadRegularCartFromStorage = z;
    }

    private void loadRegularCart() {
        in.swiggy.android.repositories.cart.data.a aVar;
        if (this.loadRegularCartFromStorage) {
            try {
                aVar = (in.swiggy.android.repositories.cart.data.a) ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).h(in.swiggy.android.repositories.cart.data.a.class, this.regularCartFileName);
            } catch (Exception e2) {
                w.e("CartIOService", e2.toString());
                aVar = null;
            }
        } else {
            aVar = null;
        }
        if (aVar == null && (aVar = this.initialRegularCartData) == null) {
            aVar = new in.swiggy.android.repositories.cart.data.a();
        }
        in.swiggy.koordinates.compass.core.b bVar = this.locationContext;
        in.swiggy.android.repositories.interfaces.a aVar2 = this.user;
        in.swiggy.android.repositories.cart.impl.c cVar = new in.swiggy.android.repositories.cart.impl.c();
        cVar.f62755c = "";
        cVar.f62756d = null;
        cVar.f62757e = null;
        cVar.f62758f = null;
        cVar.f62759g = new io.reactivex.processors.c();
        cVar.f62760h = new io.reactivex.processors.c();
        cVar.f62761i = new io.reactivex.processors.c();
        cVar.f62762j = new io.reactivex.processors.c();
        cVar.f62763k = new io.reactivex.processors.c();
        cVar.f62754a = aVar;
        cVar.b = bVar;
        cVar.f62777m = aVar2;
        this.regularCart = cVar;
    }

    @Override // in.swiggy.android.repositories.cart.a
    public synchronized in.swiggy.android.repositories.cart.interfaces.cart.a getCart(CartType cartType) {
        try {
            int i2 = AnonymousClass1.$SwitchMap$in$swiggy$android$tejas$oldapi$models$cart$CartType[cartType.ordinal()];
            if (this.regularCart == null) {
                loadRegularCart();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.regularCart;
    }

    @Override // in.swiggy.android.repositories.cart.a
    public void save(CartType cartType) {
        if (AnonymousClass1.$SwitchMap$in$swiggy$android$tejas$oldapi$models$cart$CartType[cartType.ordinal()] != 1) {
            return;
        }
        in.swiggy.android.repositories.saveablecontexts.a aVar = this.persistentContextService;
        in.swiggy.android.repositories.saveablecontexts.c cVar = (in.swiggy.android.repositories.saveablecontexts.c) aVar;
        cVar.i(this.regularCart.f62754a, this.regularCartFileName);
    }

    @Override // in.swiggy.android.repositories.cart.a
    public void wipe(CartType cartType) {
        if (AnonymousClass1.$SwitchMap$in$swiggy$android$tejas$oldapi$models$cart$CartType[cartType.ordinal()] != 1) {
            return;
        }
        ((in.swiggy.android.repositories.saveablecontexts.c) this.persistentContextService).j(this.regularCartFileName);
    }

    public CartIOService(Context context, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2, String str) {
        this(context, aVar, bVar, aVar2, str, null, true);
    }

    public CartIOService(Context context, in.swiggy.android.repositories.saveablecontexts.a aVar, in.swiggy.koordinates.compass.core.b bVar, in.swiggy.android.repositories.interfaces.a aVar2) {
        this(context, aVar, bVar, aVar2, DEFAULT_REGULAR_CART_FILE_NAME);
    }
}
