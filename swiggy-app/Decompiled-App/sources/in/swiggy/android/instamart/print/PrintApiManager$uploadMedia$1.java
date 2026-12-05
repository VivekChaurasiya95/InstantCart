package in.swiggy.android.instamart.print;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.c;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@c(c = "in.swiggy.android.instamart.print.PrintApiManager", f = "PrintApiManager.kt", l = {PayU3DS2ErrorConstants.CARD_SCHEME_NOT_SUPPORTED_ERROR_CODE}, m = "uploadMedia", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class PrintApiManager$uploadMedia$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ref$ObjectRef f54042a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f54043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f54044d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrintApiManager$uploadMedia$1(b bVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f54043c = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f54044d |= Integer.MIN_VALUE;
        return this.f54043c.a(null, this);
    }
}
