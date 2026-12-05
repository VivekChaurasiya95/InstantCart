package com.bumptech.glide.load.model;

import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k implements com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources.Theme f15345a;
    public final Resources b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f15346c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f15347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f15348e;

    public k(Resources.Theme theme, Resources resources, j jVar, int i2) {
        this.f15345a = theme;
        this.b = resources;
        this.f15346c = jVar;
        this.f15347d = i2;
    }

    @Override // com.bumptech.glide.load.data.d
    public final Class a() {
        switch (this.f15346c.f15343a) {
            case 0:
                return AssetFileDescriptor.class;
            case 1:
                return Drawable.class;
            default:
                return InputStream.class;
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c() {
        Object obj = this.f15348e;
        if (obj != null) {
            try {
                switch (this.f15346c.f15343a) {
                    case 0:
                        ((AssetFileDescriptor) obj).close();
                        break;
                    case 1:
                        break;
                    default:
                        ((InputStream) obj).close();
                        break;
                }
            } catch (IOException unused) {
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void cancel() {
    }

    @Override // com.bumptech.glide.load.data.d
    public final DataSource d() {
        return DataSource.LOCAL;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void e(Priority priority, com.bumptech.glide.load.data.c cVar) {
        Object objOpenRawResourceFd;
        try {
            j jVar = this.f15346c;
            Resources.Theme theme = this.f15345a;
            Resources resources = this.b;
            int i2 = this.f15347d;
            switch (jVar.f15343a) {
                case 0:
                    objOpenRawResourceFd = resources.openRawResourceFd(i2);
                    break;
                case 1:
                    objOpenRawResourceFd = androidx.camera.core.impl.utils.p.t(i2, jVar.b, theme);
                    break;
                default:
                    objOpenRawResourceFd = resources.openRawResource(i2);
                    break;
            }
            this.f15348e = objOpenRawResourceFd;
            cVar.f(objOpenRawResourceFd);
        } catch (Resources.NotFoundException e2) {
            cVar.b(e2);
        }
    }
}
