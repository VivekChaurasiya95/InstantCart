package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@kotlin.coroutines.jvm.internal.c(c = "in.swiggy.android.compose.screen.host.MenuComposeViewModel", f = "MenuComposeViewModel.kt", l = {2826}, m = "handleSearchResponse", v = 1)
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class MenuComposeViewModel$handleSearchResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f34354a;
    public in.swiggy.android.tejas.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34355c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f34356d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f34357e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuComposeViewModel$handleSearchResponse$1(pb pbVar, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.f34356d = pbVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f34355c = obj;
        this.f34357e |= Integer.MIN_VALUE;
        return pb.K3(this.f34356d, null, null, this);
    }
}
