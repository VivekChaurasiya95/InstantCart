package kotlin.collections;

import androidx.collection.d1;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes3.dex */
public final class j0 implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f87342a;

    public j0(Function0 function0) {
        this.f87342a = function0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new d1((Iterator) this.f87342a.invoke());
    }
}
