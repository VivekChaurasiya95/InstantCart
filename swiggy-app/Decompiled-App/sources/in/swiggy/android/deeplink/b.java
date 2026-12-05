package in.swiggy.android.deeplink;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.deeplinks.resolver.InstamartWebLinkResolver;
import kotlin.text.x;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f41414a;
    public final InstamartWebLinkResolver b;

    public b(a aVar, InstamartWebLinkResolver instamartWebLinkResolver) {
        this.f41414a = aVar;
        this.b = instamartWebLinkResolver;
    }

    @Override // in.swiggy.android.deeplink.c
    public final Bundle a(Intent intent, AppCompatActivity appCompatActivity, boolean z) {
        Context applicationContext;
        intent.getClass();
        String dataString = intent.getDataString();
        if (dataString != null) {
            if ((x.x(dataString, "https://", false) || x.x(dataString, "http://", false)) && this.b.resolve(dataString)) {
                PackageManager packageManager = appCompatActivity != null ? appCompatActivity.getPackageManager() : null;
                if (packageManager != null ? in.swiggy.android.appscanner.d.a(packageManager, "in.swiggy.android.instamart") : false) {
                    try {
                        Intent intent2 = new Intent("android.intent.action.VIEW");
                        intent2.setComponent(new ComponentName("in.swiggy.android.instamart", "in.swiggy.android.activities.DeepLinkActivity"));
                        intent2.setData(Uri.parse(dataString));
                        intent2.addFlags(268435456);
                        if (appCompatActivity != null && (applicationContext = appCompatActivity.getApplicationContext()) != null) {
                            appCompatActivity.finish();
                            applicationContext.startActivity(intent2);
                        }
                        return new Bundle();
                    } catch (ActivityNotFoundException | Exception unused) {
                        return null;
                    }
                }
            }
        }
        return this.f41414a.a(intent, appCompatActivity, z);
    }

    @Override // in.swiggy.android.deeplink.c
    public final Intent b(Intent intent) {
        return this.f41414a.b(intent);
    }
}
