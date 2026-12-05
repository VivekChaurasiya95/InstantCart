package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Intent f65836a;
    public Drawable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final PackageManager f65837c;

    public a(Context context) {
        this.f65837c = context.getPackageManager();
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Drawable a() {
        return this.b;
    }

    public final void e(ResolveInfo resolveInfo) {
        this.b = resolveInfo.loadIcon(this.f65837c);
    }
}
