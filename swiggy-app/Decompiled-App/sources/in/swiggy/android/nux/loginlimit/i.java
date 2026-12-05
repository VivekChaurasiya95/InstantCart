package in.swiggy.android.nux.loginlimit;

import android.app.Application;
import android.content.Context;
import androidx.work.impl.model.j;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends j implements in.swiggy.android.mvvm.services.j {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f60626k = h.class.getSimpleName().toString();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Application f60627e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public u1 f60628f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public in.swiggy.android.repositories.interfaces.a f60629g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public in.swiggy.android.navigation.a f60630h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public in.swiggy.android.feature.logout.b f60631i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public in.swiggy.android.commons.ozone.a f60632j;

    public i(LoginLimitErrorActivity loginLimitErrorActivity) {
        super(loginLimitErrorActivity);
        Context applicationContext = loginLimitErrorActivity.getApplicationContext();
        applicationContext.getClass();
        this.f60627e = (Application) applicationContext;
    }
}
