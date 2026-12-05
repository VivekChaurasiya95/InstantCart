package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import androidx.appcompat.app.AppCompatActivity;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.g;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.j;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.l;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.n;
import in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.p;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.List;
import kotlin.collections.a0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d implements b {

    @NotNull
    public static final c Companion = new c();
    public final AppCompatActivity b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final SharedPreferences f65864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65865d;

    public d(AppCompatActivity appCompatActivity, SharedPreferences sharedPreferences, String str) {
        sharedPreferences.getClass();
        str.getClass();
        this.b = appCompatActivity;
        this.f65864c = sharedPreferences;
        this.f65865d = str;
    }

    public final List D(Uri uri, ShareRequestPayload shareRequestPayload) {
        uri.getClass();
        shareRequestPayload.getClass();
        String str = shareRequestPayload.f65829a;
        String str2 = shareRequestPayload.b;
        SharedPreferences sharedPreferences = this.f65864c;
        sharedPreferences.getClass();
        String str3 = this.f65865d;
        str3.getClass();
        AppCompatActivity appCompatActivity = this.b;
        return a0.j(new j(appCompatActivity, uri), new g(appCompatActivity, uri, str3), new p(appCompatActivity, uri, str), new n(appCompatActivity, sharedPreferences, uri, str), new l(appCompatActivity, uri, str, str2));
    }

    public final void E(ShareRequestPayload shareRequestPayload, String str, SwiggyLynxWebView swiggyLynxWebView) {
        Activity activity;
        AppCompatActivity appCompatActivity = this.b;
        shareRequestPayload.getClass();
        str.getClass();
        try {
            Intent action = new Intent().setAction("android.intent.action.SEND");
            action.putExtra("androidx.core.app.EXTRA_CALLING_PACKAGE", appCompatActivity.getPackageName());
            action.putExtra("android.support.v4.app.EXTRA_CALLING_PACKAGE", appCompatActivity.getPackageName());
            action.addFlags(524288);
            Context baseContext = appCompatActivity;
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    activity = null;
                    break;
                } else {
                    if (baseContext instanceof Activity) {
                        activity = (Activity) baseContext;
                        break;
                    }
                    baseContext = ((ContextWrapper) baseContext).getBaseContext();
                }
            }
            if (activity != null) {
                ComponentName componentName = activity.getComponentName();
                action.putExtra("androidx.core.app.EXTRA_CALLING_ACTIVITY", componentName);
                action.putExtra("android.support.v4.app.EXTRA_CALLING_ACTIVITY", componentName);
            }
            action.setType("text/plain");
            String str2 = shareRequestPayload.f65829a;
            if (str2 == null) {
                str2 = "";
            }
            action.putExtra("android.intent.extra.TEXT", (CharSequence) str2);
            String str3 = shareRequestPayload.b;
            action.setAction("android.intent.action.SEND");
            action.removeExtra("android.intent.extra.STREAM");
            action.setClipData(null);
            action.setFlags(action.getFlags() & (-2));
            Intent intentCreateChooser = Intent.createChooser(action, str3);
            intentCreateChooser.getClass();
            if (intentCreateChooser.resolveActivity(appCompatActivity.getPackageManager()) != null) {
                appCompatActivity.startActivity(intentCreateChooser);
            }
            com.swiggy.lynx.model.response.a aVar = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.b(str, 0, null, aVar, aVar.serializer());
        } catch (Exception e2) {
            String message = e2.getMessage();
            com.swiggy.lynx.model.response.a aVar2 = com.swiggy.lynx.model.response.a.INSTANCE;
            swiggyLynxWebView.a(str, 1, message, aVar2, aVar2.serializer());
        }
    }

    @Override // com.swiggy.lynx.plugin.a
    public final List e() {
        b.Companion.getClass();
        return a0.e(a.b, a.f65834c, a.f65835d);
    }
}
