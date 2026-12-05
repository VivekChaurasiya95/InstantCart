package com.bumptech.glide.load.model;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class j implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15343a;
    public final Context b;

    public /* synthetic */ j(Context context, int i2) {
        this.f15343a = i2;
        this.b = context;
    }

    @Override // com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        int i2 = this.f15343a;
        int i3 = 1;
        Context context = this.b;
        switch (i2) {
            case 0:
                return new b(context, this);
            case 1:
                return new b(context, this);
            case 2:
                return new b(context, this);
            case 3:
                return new d(context, i3);
            case 4:
                return new b(context, b0Var.b(Integer.class, AssetFileDescriptor.class));
            case 5:
                return new b(context, b0Var.b(Integer.class, InputStream.class));
            case 6:
                return new com.bumptech.glide.load.model.stream.b(context, 0);
            default:
                return new com.bumptech.glide.load.model.stream.b(context, 1);
        }
    }
}
