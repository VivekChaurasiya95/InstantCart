package in.swiggy.android.application;

import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.ui.platform.l;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements ComponentCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f30190a;
    public final /* synthetic */ Executor b;

    public g(h hVar, Executor executor) {
        this.f30190a = hVar;
        this.b = executor;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
        h hVar = this.f30190a;
        boolean z = hVar.f30202m > 0;
        if (z) {
            this.b.execute(new l(3, new d(hVar, Resources.getSystem().getConfiguration().uiMode, z)));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
