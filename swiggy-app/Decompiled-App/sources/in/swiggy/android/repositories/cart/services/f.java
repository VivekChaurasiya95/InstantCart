package in.swiggy.android.repositories.cart.services;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62780a;
    public final /* synthetic */ MroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f62782d;

    public /* synthetic */ f(MroCartService mroCartService, String str, String str2, int i2) {
        this.f62780a = i2;
        this.b = mroCartService;
        this.f62781c = str;
        this.f62782d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62780a;
        String str = this.f62782d;
        String str2 = this.f62781c;
        MroCartService mroCartService = this.b;
        MroRetainedState mroRetainedState = (MroRetainedState) obj;
        switch (i2) {
            case 0:
                return MroCartService.retainCartSourceMetadata$lambda$1(mroCartService, str2, str, mroRetainedState);
            default:
                return MroCartService.retainReviewedCartId$lambda$1(mroCartService, str2, str, mroRetainedState);
        }
    }
}
