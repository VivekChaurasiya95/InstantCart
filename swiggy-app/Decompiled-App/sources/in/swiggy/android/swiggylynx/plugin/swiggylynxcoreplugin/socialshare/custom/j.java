package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends a {

    @NotNull
    public static final i Companion = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f65851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f65852e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, Uri uri) {
        super(context);
        uri.getClass();
        this.f65851d = context;
        this.f65852e = uri;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Intent b() {
        if (this.f65836a == null) {
            Context context = this.f65851d;
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("com.instagram.share.ADD_TO_STORY");
            intent.putExtra("source_application", context.getPackageName());
            intent.setDataAndType(this.f65852e, "image/png");
            intent.setPackage("com.instagram.android");
            intent.setFlags(1);
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            if (resolveInfoResolveActivity != null) {
                e(resolveInfoResolveActivity);
                this.f65836a = intent;
            }
        }
        return this.f65836a;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String c() {
        return "Instagram";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String d() {
        return "Stories";
    }
}
