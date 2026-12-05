package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements w {
    public static final e0 b = new e0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15335a;

    public /* synthetic */ e0(int i2) {
        this.f15335a = i2;
    }

    @Override // com.bumptech.glide.load.model.w
    public final v a(b0 b0Var) {
        switch (this.f15335a) {
            case 0:
                return g0.b;
            case 1:
                return new d(new com.moengage.core.internal.utils.a(18), 0);
            case 2:
                return new d(new in.swiggy.android.commonsui.ui.fragment.e(18), 0);
            case 3:
                return new g();
            case 4:
                return new d0(b0Var.b(Uri.class, AssetFileDescriptor.class), 0);
            case 5:
                return new d0(b0Var.b(Uri.class, ParcelFileDescriptor.class), 0);
            case 6:
                return new d0(b0Var.b(Uri.class, InputStream.class), 0);
            default:
                return new j0(b0Var.b(m.class, InputStream.class));
        }
    }
}
