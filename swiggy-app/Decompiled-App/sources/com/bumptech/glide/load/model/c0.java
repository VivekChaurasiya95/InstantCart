package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15331a;
    public final Resources b;

    public /* synthetic */ c0(int i2, Resources resources) {
        this.f15331a = i2;
        this.b = resources;
    }

    @Override // com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        int i2 = this.f15331a;
        Resources resources = this.b;
        switch (i2) {
            case 0:
                return new b(resources, b0Var.b(Uri.class, AssetFileDescriptor.class));
            case 1:
                return new b(resources, b0Var.b(Uri.class, InputStream.class));
            default:
                return new b(resources, g0.b);
        }
    }
}
