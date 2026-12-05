package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import in.swiggy.android.commons.utils.c0;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class p extends a {

    @NotNull
    public static final o Companion = new o();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f65861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Uri f65862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f65863f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Context context, Uri uri, String str) {
        super(context);
        uri.getClass();
        this.f65861d = context;
        this.f65862e = uri;
        this.f65863f = str;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Intent b() {
        if (this.f65836a == null) {
            Regex regex = c0.f31945a;
            Intent intentC = c0.c(this.f65862e, this.f65863f);
            intentC.setPackage("com.whatsapp");
            ResolveInfo resolveInfoResolveActivity = this.f65861d.getPackageManager().resolveActivity(intentC, 0);
            if (resolveInfoResolveActivity != null) {
                this.b = resolveInfoResolveActivity.loadIcon(this.f65837c);
                this.f65836a = intentC;
            }
        }
        return this.f65836a;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String c() {
        return "WhatsApp";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String d() {
        return null;
    }
}
