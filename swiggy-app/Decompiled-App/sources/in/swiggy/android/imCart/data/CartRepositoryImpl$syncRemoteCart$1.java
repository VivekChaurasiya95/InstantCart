package in.swiggy.android.imCart.data;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import in.swiggy.android.imCart.data.network.PostCartSource;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.CartRepositoryImpl", f = "CartRepositoryImpl.kt", l = {84, 85, 87, 88, 89, 93, 93, 102, PayU3DS2ErrorConstants.TXN_AMOUNT_ERROR_CODE}, m = "syncRemoteCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRepositoryImpl$syncRemoteCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public in.swiggy.android.instamart_base.store.m f52221a;
    public in.swiggy.koordinates.compass.core.dataModels.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PostCartSource f52222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f52223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i f52224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f52225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f52226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f52227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f52228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f52229j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRepositoryImpl$syncRemoteCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52228i = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52227h = obj;
        this.f52229j |= Integer.MIN_VALUE;
        return this.f52228i.d(null, null, null, null, this);
    }
}
