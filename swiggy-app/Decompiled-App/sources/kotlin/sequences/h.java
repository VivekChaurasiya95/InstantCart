package kotlin.sequences;

import java.util.Iterator;
import kotlin.collections.i0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class h implements Sequence, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final h f87518a = new h();

    @Override // kotlin.sequences.e
    public final Sequence a(int i2) {
        return f87518a;
    }

    @Override // kotlin.sequences.e
    public final Sequence b(int i2) {
        return f87518a;
    }

    @Override // kotlin.sequences.Sequence
    public final Iterator iterator() {
        return i0.f87341a;
    }
}
