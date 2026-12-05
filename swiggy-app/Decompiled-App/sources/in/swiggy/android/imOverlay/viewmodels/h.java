package in.swiggy.android.imOverlay.viewmodels;

import android.os.Bundle;
import in.swiggy.android.swiggylynx.ui.LynxActivity;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends in.swiggy.android.mvvm.aarch.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f52727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f52728e;

    public final void R3(Bundle bundle) {
        boolean z = bundle != null ? bundle.getBoolean("refresh_cart_after_mini_pdp") : false;
        this.f52727d = z;
        this.f52728e = !z;
    }

    public final void S3() {
        this.f52727d = true;
    }

    public final void T3() {
        if (this.f52728e) {
            in.swiggy.android.swiggylynx.ui.h hVar = LynxActivity.Companion;
            boolean z = this.f52727d;
            hVar.getClass();
            LynxActivity.s3 = z;
        }
    }
}
