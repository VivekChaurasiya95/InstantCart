package androidx.loader.app;

import androidx.lifecycle.Observer;
import com.google.android.exoplayer2.text.cea.i;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;

/* JADX INFO: loaded from: classes3.dex */
public final class c implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f10886a;
    public boolean b = false;

    public c(com.google.android.gms.auth.api.signin.internal.c cVar, i iVar) {
        this.f10886a = iVar;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.b = true;
        SignInHubActivity signInHubActivity = (SignInHubActivity) this.f10886a.b;
        signInHubActivity.setResult(signInHubActivity.f20502l, signInHubActivity.f20503m);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.f10886a.toString();
    }
}
