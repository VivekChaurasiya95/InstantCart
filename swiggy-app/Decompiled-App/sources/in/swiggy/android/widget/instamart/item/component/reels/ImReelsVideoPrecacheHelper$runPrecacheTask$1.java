package in.swiggy.android.widget.instamart.item.component.reels;

import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.widget.instamart.item.component.reels.ImReelsVideoPrecacheHelper", f = "ImReelsVideoPrecacheHelper.kt", l = {PayU3DS2ErrorConstants.BIN_INFO_API_CARD_NOT_SUPPORTED_ERROR_CODE}, m = "runPrecacheTask", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class ImReelsVideoPrecacheHelper$runPrecacheTask$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f74016a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ e f74017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f74018d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImReelsVideoPrecacheHelper$runPrecacheTask$1(e eVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f74017c = eVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f74018d |= Integer.MIN_VALUE;
        return e.a(this.f74017c, null, null, this);
    }
}
