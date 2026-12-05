package in.swiggy.android.repositories.cart.services;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class h implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62785a;
    public final /* synthetic */ MroCartService b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62786c;

    public /* synthetic */ h(MroCartService mroCartService, String str, int i2) {
        this.f62785a = i2;
        this.b = mroCartService;
        this.f62786c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.f62785a;
        String str = this.f62786c;
        MroCartService mroCartService = this.b;
        switch (i2) {
            case 0:
                return Boolean.valueOf(MroCartService.clearRetainedMetadata$lambda$0$0(mroCartService, str, (MroScopeMetadata) obj));
            case 1:
                return Boolean.valueOf(MroCartService.updateScopeMetadata$lambda$1(mroCartService, str, (MroScopeMetadata) obj));
            case 2:
                return MroCartService.subscribeCartChangesForScope$lambda$0$2(mroCartService, str, (String) obj);
            case 3:
                return MroCartService.subscribeCartChangesForScope$lambda$0$4(mroCartService, str, (Unit) obj);
            case 4:
                return MroCartService.clearRetainedMetadata$lambda$0(mroCartService, str, (MroRetainedState) obj);
            default:
                return MroCartService.retainLastCheckoutScope$lambda$0(mroCartService, str, (MroRetainedState) obj);
        }
    }
}
