package in.swiggy.android.config;

import androidx.activity.f0;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ConfigUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f39040a;

    public b(c cVar) {
        this.f39040a = cVar;
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onError(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        firebaseRemoteConfigException.getClass();
    }

    @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
    public final void onUpdate(ConfigUpdate configUpdate) {
        configUpdate.getClass();
        if (configUpdate.getUpdatedKeys().contains("android_settings_config")) {
            c cVar = this.f39040a;
            cVar.f39045f.activate().g(new f0(new a(this, cVar), 23));
        }
    }
}
