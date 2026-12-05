package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import in.swiggy.android.commons.utils.c0;
import java.util.List;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class n extends a {

    @NotNull
    public static final m Companion = new m();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f65857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f65858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f65860g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(Context context, SharedPreferences sharedPreferences, Uri uri, String str) {
        super(context);
        sharedPreferences.getClass();
        uri.getClass();
        this.f65857d = context;
        this.f65858e = uri;
        this.f65859f = str;
        String string = sharedPreferences.getString("twitter_activities", "com.twitter.composer.ComposerActivity");
        this.f65860g = StringsKt__StringsKt.split$default(string == null ? "" : string, new String[]{","}, false, 0, 6, null);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Intent b() {
        if (this.f65836a == null) {
            Regex regex = c0.f31945a;
            Intent intentC = c0.c(this.f65858e, this.f65859f);
            intentC.setPackage("com.twitter.android");
            List<ResolveInfo> listQueryIntentActivities = this.f65857d.getPackageManager().queryIntentActivities(intentC, 0);
            listQueryIntentActivities.getClass();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                String str = activityInfo.targetActivity;
                if (str == null) {
                    str = activityInfo.name;
                }
                if (this.f65860g.contains(str)) {
                    this.b = resolveInfo.loadIcon(this.f65837c);
                    intentC.setComponent(new ComponentName("com.twitter.android", activityInfo.name));
                    this.f65836a = intentC;
                }
            }
        }
        return this.f65836a;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String c() {
        return "Twitter";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String d() {
        return "Tweet";
    }
}
