package kotlin.collections;

import androidx.collection.d1;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public final class v implements Iterable, kotlin.jvm.internal.markers.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87352a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v(Object obj, int i2) {
        this.f87352a = i2;
        this.b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.f87352a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new d1((Object[]) obj);
            case 1:
                return new kotlin.text.b((kotlin.text.c) obj);
            default:
                return new kotlin.p((kotlinx.serialization.internal.a0) obj);
        }
    }
}
