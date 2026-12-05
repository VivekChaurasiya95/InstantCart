package com.bumptech.glide.load.resource.drawable;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import androidx.camera.core.impl.utils.p;
import androidx.core.view.d2;
import com.bumptech.glide.load.engine.c0;
import com.bumptech.glide.load.g;
import com.bumptech.glide.load.h;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class f implements h {
    public static final com.bumptech.glide.load.f b = new com.bumptech.glide.load.f("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme", null, com.bumptech.glide.load.f.f15317e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15454a;

    public f(Context context) {
        this.f15454a = context.getApplicationContext();
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, g gVar) {
        String scheme = ((Uri) obj).getScheme();
        return scheme != null && scheme.equals("android.resource");
    }

    @Override // com.bumptech.glide.load.h
    public final /* bridge */ /* synthetic */ c0 b(Object obj, int i2, int i3, g gVar) {
        return c((Uri) obj, gVar);
    }

    public final c0 c(Uri uri, g gVar) {
        Context contextCreatePackageContext;
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            d2.o(uri, "Package name for ", " is null or empty");
            return null;
        }
        Context context = this.f15454a;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e2) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e2);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                com.facebook.appevents.h.g(uri, "Failed to find resource id for: ");
                return null;
            }
        } else {
            if (pathSegments.size() != 1) {
                com.facebook.appevents.h.g(uri, "Unrecognized Uri format: ");
                return null;
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e3) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e3);
            }
        }
        Resources.Theme theme = authority.equals(context.getPackageName()) ? (Resources.Theme) gVar.c(b) : null;
        return e.e(theme == null ? p.u(context, contextCreatePackageContext, identifier) : p.t(identifier, context, theme));
    }
}
