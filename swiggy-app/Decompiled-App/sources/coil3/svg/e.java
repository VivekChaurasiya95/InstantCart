package coil3.svg;

import coil3.decode.h;
import coil3.decode.i;
import coil3.fetch.k;
import coil3.request.l;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okio.BufferedSource;
import org.apache.commons.io.FileUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f13857a = c.f13853a;
    public final Function1 b = f.f13860g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13858c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13859d = true;

    @Override // coil3.decode.h
    public final i a(k kVar, l lVar) {
        if (!Intrinsics.e(kVar.b, "image/svg+xml")) {
            BufferedSource bufferedSourceSource = kVar.f13604a.source();
            if (!bufferedSourceSource.O(0L, a.b) || bufferedSourceSource.c1(FileUtils.ONE_KB, a.f13851a) == -1) {
                return null;
            }
        }
        return new f(kVar.f13604a, lVar, this.f13857a, this.b, this.f13858c, this.f13859d);
    }
}
