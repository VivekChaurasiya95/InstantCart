package kotlin.ranges;

import java.util.Iterator;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    public static final a f87478d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f87479a;
    public final char b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f87480c = 1;

    public b(char c2, char c3) {
        this.f87479a = c2;
        this.b = (char) com.bumptech.glide.d.R(c2, c3, 1);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new c(this.f87479a, this.b, this.f87480c);
    }
}
