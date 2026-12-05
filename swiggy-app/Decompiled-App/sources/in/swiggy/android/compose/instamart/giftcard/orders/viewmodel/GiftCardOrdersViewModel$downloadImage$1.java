package in.swiggy.android.compose.instamart.giftcard.orders.viewmodel;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.t;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.instamart.giftcard.orders.viewmodel.GiftCardOrdersViewModel", f = "GiftCardOrdersViewModel.kt", l = {277, 278}, m = "downloadImage", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class GiftCardOrdersViewModel$downloadImage$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f33455a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h f33456c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftCardOrdersViewModel$downloadImage$1(h hVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f33456c = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f33457d |= Integer.MIN_VALUE;
        return h.R3(this.f33456c, null, this);
    }
}
