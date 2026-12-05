package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11402a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f11406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f11407g;

    public c2(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f11407g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f11402a = -1;
        this.b = Integer.MIN_VALUE;
        this.f11403c = false;
        this.f11404d = false;
        this.f11405e = false;
        int[] iArr = this.f11406f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
