package in.swiggy.android.discovery.usecases;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class k0 implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ref$BooleanRef f42862a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ in.swiggy.android.dovoucher.usecase.d f42863c;

    public /* synthetic */ k0(Ref$BooleanRef ref$BooleanRef, kotlinx.coroutines.d0 d0Var, in.swiggy.android.dovoucher.usecase.d dVar) {
        this.f42862a = ref$BooleanRef;
        this.b = d0Var;
        this.f42863c = dVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Boolean bool = (Boolean) obj;
        Ref$BooleanRef ref$BooleanRef = this.f42862a;
        if (ref$BooleanRef.f87424a && !bool.booleanValue()) {
            kotlinx.coroutines.n.w(this.b, null, null, new DiscoveryListingUseCase$observeUserLogoutForVoucherCartClear$disposable$1$1(this.f42863c, null), 3);
        }
        bool.getClass();
        ref$BooleanRef.f87424a = bool.booleanValue();
        return Unit.f87273a;
    }
}
