package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.c0;
import com.caverock.androidsvg.SVGParseException;
import com.caverock.androidsvg.d0;
import com.caverock.androidsvg.j2;
import com.caverock.androidsvg.q1;
import com.caverock.androidsvg.s0;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class y implements com.bumptech.glide.load.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15447a;

    public /* synthetic */ y(int i2) {
        this.f15447a = i2;
    }

    @Override // com.bumptech.glide.load.h
    public final boolean a(Object obj, com.bumptech.glide.load.g gVar) {
        switch (this.f15447a) {
            case 0:
                return true;
            case 1:
                return true;
            case 2:
                return true;
            default:
                InputStream inputStream = (InputStream) obj;
                inputStream.getClass();
                gVar.getClass();
                return StringsKt.K(new String(in.swiggy.android.widget.list.unserviceable.restaurant.di.b.I(inputStream), Charsets.UTF_8), "<svg", false);
        }
    }

    @Override // com.bumptech.glide.load.h
    public final c0 b(Object obj, int i2, int i3, com.bumptech.glide.load.g gVar) throws IOException {
        switch (this.f15447a) {
            case 0:
                return new com.bumptech.glide.load.resource.c((Bitmap) obj);
            case 1:
                return com.bumptech.glide.load.resource.drawable.e.e((Drawable) obj);
            case 2:
                return new com.bumptech.glide.load.resource.file.a((File) obj);
            default:
                InputStream inputStream = (InputStream) obj;
                inputStream.getClass();
                gVar.getClass();
                try {
                    q1 q1VarF = new j2().f(inputStream);
                    float fA = q1VarF.a();
                    s0 s0Var = q1VarF.f15804a;
                    if (fA == -1.0f) {
                        float f2 = i2;
                        if (s0Var == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        s0Var.r = new d0(f2);
                        float f3 = i3;
                        s0 s0Var2 = q1VarF.f15804a;
                        if (s0Var2 == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        s0Var2.s = new d0(f3);
                    } else {
                        float f4 = i3;
                        float f5 = fA * f4;
                        if (s0Var == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        s0Var.r = new d0(f5);
                        s0 s0Var3 = q1VarF.f15804a;
                        if (s0Var3 == null) {
                            throw new IllegalArgumentException("SVG document is empty");
                        }
                        s0Var3.s = new d0(f4);
                    }
                    return new com.bumptech.glide.load.resource.c(q1VarF);
                } catch (SVGParseException e2) {
                    throw new IOException("Cannot load SVG from stream", e2);
                }
        }
    }
}
