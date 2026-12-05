package in.swiggy.android.menupage.utils.cart;

import android.content.Context;
import android.content.SharedPreferences;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.repositories.cart.services.ICartService;
import in.swiggy.android.tejas.apiinterface.ICheckoutClientCartApi;
import kotlinx.coroutines.flow.f0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends in.swiggy.android.tejas.coroutineUtils.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ICheckoutClientCartApi f56789a;
    public final dagger.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f56790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.feature.payment.services.interfaces.a f56791d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f56792e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final SharedPreferences f56793f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f56794g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final IFeatureFlags f56795h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(ICheckoutClientCartApi iCheckoutClientCartApi, dagger.a aVar, Context context, in.swiggy.android.feature.payment.services.interfaces.a aVar2, in.swiggy.android.commons.utils.contextservice.c cVar, SharedPreferences sharedPreferences, in.swiggy.android.repositories.interfaces.a aVar3, IFeatureFlags iFeatureFlags) {
        super(0);
        aVar.getClass();
        context.getClass();
        aVar2.getClass();
        cVar.getClass();
        sharedPreferences.getClass();
        aVar3.getClass();
        iFeatureFlags.getClass();
        this.f56789a = iCheckoutClientCartApi;
        this.b = aVar;
        this.f56790c = context;
        this.f56791d = aVar2;
        this.f56792e = cVar;
        this.f56793f = sharedPreferences;
        this.f56794g = aVar3;
        this.f56795h = iFeatureFlags;
    }

    @Override // in.swiggy.android.tejas.coroutineUtils.e
    public final kotlinx.coroutines.flow.g a(Object obj) {
        ICartService iCartService = (ICartService) obj;
        iCartService.getClass();
        return new f0(new UpdateCartUsecase$execute$1(iCartService, this, null));
    }
}
