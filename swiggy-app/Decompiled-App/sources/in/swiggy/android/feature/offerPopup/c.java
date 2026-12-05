package in.swiggy.android.feature.offerPopup;

import androidx.activity.d0;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49632a = 0;

    public c() {
        super(true);
    }

    @Override // androidx.activity.d0
    public final void handleOnBackPressed() {
        switch (this.f49632a) {
            case 0:
                LogInstrumentation.d("OfferInfoPopupFragment", "handleOnBackPressed: called");
                break;
        }
    }

    public /* synthetic */ c(boolean z) {
        super(z);
    }

    private final void a() {
    }
}
