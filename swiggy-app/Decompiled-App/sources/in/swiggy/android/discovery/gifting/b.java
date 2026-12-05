package in.swiggy.android.discovery.gifting;

import androidx.appcompat.app.AppCompatActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f41968a;
    public final in.swiggy.android.activities.activitywrapper.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f41969c;

    public b(AppCompatActivity appCompatActivity, in.swiggy.android.deeplink.c cVar, in.swiggy.android.activities.activitywrapper.a aVar) {
        appCompatActivity.getClass();
        cVar.getClass();
        this.f41968a = cVar;
        this.b = aVar;
        this.f41969c = new WeakReference(appCompatActivity);
    }
}
