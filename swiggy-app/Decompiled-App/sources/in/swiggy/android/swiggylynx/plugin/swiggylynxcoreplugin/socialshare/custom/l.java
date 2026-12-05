package in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import in.swiggy.android.commons.utils.c0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements h {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f65853a;
    public final Uri b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65854c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65855d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f65856e;

    public l(Context context, Uri uri, String str, String str2) {
        uri.getClass();
        this.f65853a = context;
        this.b = uri;
        this.f65854c = str;
        this.f65855d = str2;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Drawable a() {
        Drawable drawable;
        if (this.f65856e == null && (drawable = this.f65853a.getDrawable(in.swiggy.android.swiggylynx.d.icon_more)) != null) {
            this.f65856e = drawable;
        }
        Drawable drawable2 = this.f65856e;
        if (drawable2 != null) {
            return drawable2;
        }
        Intrinsics.l("icon");
        throw null;
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final Intent b() {
        Regex regex = c0.f31945a;
        return c0.b(this.b, this.f65854c, this.f65855d);
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String c() {
        return "More";
    }

    @Override // in.swiggy.android.swiggylynx.plugin.swiggylynxcoreplugin.socialshare.custom.h
    public final String d() {
        return null;
    }
}
