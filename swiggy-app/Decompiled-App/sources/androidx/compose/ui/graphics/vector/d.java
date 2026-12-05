package androidx.compose.ui.graphics.vector;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7277a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f7278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f7279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f7280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f7281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f7282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f7283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f7284i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f7285j;

    public d(String str, float f2, float f3, float f4, float f5, float f6, float f7, float f8, List list, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        f2 = (i2 & 2) != 0 ? 0.0f : f2;
        f3 = (i2 & 4) != 0 ? 0.0f : f3;
        f4 = (i2 & 8) != 0 ? 0.0f : f4;
        f5 = (i2 & 16) != 0 ? 1.0f : f5;
        f6 = (i2 & 32) != 0 ? 1.0f : f6;
        f7 = (i2 & 64) != 0 ? 0.0f : f7;
        f8 = (i2 & 128) != 0 ? 0.0f : f8;
        list = (i2 & 256) != 0 ? i0.f7348a : list;
        ArrayList arrayList = new ArrayList();
        this.f7277a = str;
        this.b = f2;
        this.f7278c = f3;
        this.f7279d = f4;
        this.f7280e = f5;
        this.f7281f = f6;
        this.f7282g = f7;
        this.f7283h = f8;
        this.f7284i = list;
        this.f7285j = arrayList;
    }
}
