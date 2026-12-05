package in.swiggy.android.swiggylynx.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lin/swiggy/android/swiggylynx/ui/LynxActivityTransparent;", "Lin/swiggy/android/swiggylynx/ui/LynxActivity;", "<init>", "()V", "swiggylynx"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class LynxActivityTransparent extends LynxActivity {
    @Override // in.swiggy.android.swiggylynx.ui.LynxActivity, in.swiggy.android.swiggylynx.webviewclient.b
    public final void b1(boolean z) {
        View view;
        View view2;
        this.W2 = z;
        if (!z) {
            in.swiggy.android.lottieloader.databinding.a aVar = this.A2;
            if (aVar != null && (view = aVar.f10142e) != null) {
                view.setVisibility(8);
            }
            in.swiggy.android.web.loader.b bVar = this.V2;
            if (bVar != null) {
                bVar.c();
            }
            FrameLayout frameLayout = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            if (O0().h()) {
                O0().d();
                return;
            }
            return;
        }
        if (A1() && this.A2 != null) {
            E1(false);
            in.swiggy.android.lottieloader.databinding.a aVar2 = this.A2;
            if (aVar2 == null || (view2 = aVar2.f10142e) == null) {
                return;
            }
            view2.setVisibility(0);
            return;
        }
        LynxActivity.Companion.getClass();
        if (h.b() && (!Intrinsics.e(this.T2, "instamart") || !((in.swiggy.android.discovery.datamanager.c) d1()).w())) {
            E1(false);
            in.swiggy.android.web.loader.b bVar2 = this.V2;
            if (bVar2 != null) {
                bVar2.d();
                return;
            }
            return;
        }
        if (O0().h()) {
            E1(false);
            O0().i();
        } else if (this.P2 && this.O2 && ((in.swiggy.android.web.tejas.resources.j) this.l3.getF87262a()).a()) {
            E1(true);
            FrameLayout frameLayout2 = (FrameLayout) findViewById(in.swiggy.android.swiggylynx.e.loaderContainer);
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
    }

    @Override // in.swiggy.android.swiggylynx.ui.LynxActivity, dagger.android.support.DaggerAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SwiggyLynxWebView swiggyLynxWebView = this.C0;
        if (swiggyLynxWebView != null) {
            swiggyLynxWebView.setBackgroundColor(0);
        }
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
    }
}
