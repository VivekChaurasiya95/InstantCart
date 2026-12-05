package in.swiggy.android.discovery.dynamicbottombar;

import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.DeepLinkActivity;
import in.swiggy.android.activities.HomeActivity;
import in.swiggy.android.activities.IMLauncherActivity;
import in.swiggy.android.bottombar.l;
import kotlin.Lazy;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.deeplink.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.play.core.integrity.d f41802a;
    public String b;

    public b(com.google.android.play.core.integrity.d dVar) {
        this.f41802a = dVar;
    }

    public final boolean a(AppCompatActivity appCompatActivity, String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        Lazy lazy = l.f30816a;
        if (l.f(str)) {
            return false;
        }
        return ((appCompatActivity instanceof HomeActivity) || (appCompatActivity instanceof DeepLinkActivity) || (appCompatActivity instanceof IMLauncherActivity)) && this.f41802a.h(str) != null;
    }
}
