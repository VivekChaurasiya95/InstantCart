package in.swiggy.android.apputils;

import android.content.Intent;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.activities.HomeActivity;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.deeplink.c f30321a;
    public final in.swiggy.android.commoninterfaces.a b;

    public e(in.swiggy.android.deeplink.c cVar, in.swiggy.android.commoninterfaces.a aVar) {
        cVar.getClass();
        aVar.getClass();
        this.f30321a = cVar;
        this.b = aVar;
    }

    public final void a(AppCompatActivity appCompatActivity, String str) {
        str.getClass();
        appCompatActivity.getClass();
        if (in.swiggy.android.dodineoutwidgets.di.a.B(str)) {
            this.b.getClass();
            Intent intent = new Intent(appCompatActivity, (Class<?>) HomeActivity.class);
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.addFlags(603979776);
            this.f30321a.a(intent, appCompatActivity, true);
        }
    }
}
