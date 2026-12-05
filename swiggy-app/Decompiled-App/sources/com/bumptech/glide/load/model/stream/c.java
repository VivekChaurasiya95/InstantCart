package com.bumptech.glide.load.model.stream;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.load.model.b0;
import com.bumptech.glide.load.model.v;
import com.bumptech.glide.load.model.w;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class c implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f15364a;
    public final Class b;

    public c(Context context, Class cls) {
        this.f15364a = context;
        this.b = cls;
    }

    @Override // com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        Class cls = this.b;
        return new e(this.f15364a, b0Var.b(File.class, cls), b0Var.b(Uri.class, cls), cls);
    }
}
