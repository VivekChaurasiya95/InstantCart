package in.swiggy.android.imCart.data;

import com.google.mlkit.common.MlKitException;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.imCart.data.CartRepositoryImpl", f = "CartRepositoryImpl.kt", l = {181, 183, 185, 187, 190, 191, 192, MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR, MlKitException.CODE_SCANNER_TASK_IN_PROGRESS}, m = "updateCart", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class CartRepositoryImpl$updateCart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f52230a;
    public in.swiggy.koordinates.compass.core.dataModels.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f52231c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public in.swiggy.android.imCart.operations.i f52232d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f52233e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f52234f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ a f52235g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f52236h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CartRepositoryImpl$updateCart$1(a aVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f52235g = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f52234f = obj;
        this.f52236h |= Integer.MIN_VALUE;
        return this.f52235g.e(null, null, null, null, this);
    }
}
