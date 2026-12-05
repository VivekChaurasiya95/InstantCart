package com.google.android.odml.image;

import android.graphics.Rect;
import android.media.Image;
import java.io.Closeable;

/* JADX INFO: loaded from: classes4.dex */
public class MlImage implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a f22609a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22610c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22611d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f22612e;

    public MlImage(in.swiggy.android.widget.horizontal.menu.item.v2.compose.factory.a aVar, int i2, Rect rect, int i3, int i4) {
        this.f22609a = aVar;
        this.b = i2;
        new Rect().set(rect);
        this.f22610c = i3;
        this.f22611d = i4;
        this.f22612e = 1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        int i2 = this.f22612e - 1;
        this.f22612e = i2;
        if (i2 == 0) {
            ((Image) this.f22609a.f73254a).close();
        }
    }
}
