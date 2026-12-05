package in.swiggy.android.databinding;

import in.swiggy.android.discovery.crouton.DiscoveryCardCroutonViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41374a;
    public DiscoveryCardCroutonViewModel b;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41374a) {
            case 0:
                this.b.onCloseCroutonClick();
                break;
            default:
                this.b.onClick();
                break;
        }
        return null;
    }
}
