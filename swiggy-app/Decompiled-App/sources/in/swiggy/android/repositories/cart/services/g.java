package in.swiggy.android.repositories.cart.services;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MroCartService f62783a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f62784c;

    public /* synthetic */ g(MroCartService mroCartService, String str, boolean z) {
        this.f62783a = mroCartService;
        this.b = str;
        this.f62784c = z;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return MroCartService.subscribeCartChangesForScope$lambda$0(this.f62783a, this.b, this.f62784c);
    }
}
