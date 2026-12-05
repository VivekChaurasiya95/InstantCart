package kotlinx.datetime.internal.format.parser;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f88385a;
    public final List b;

    public m(List list, List list2) {
        list.getClass();
        list2.getClass();
        this.f88385a = list;
        this.b = list2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(CollectionsKt.b0(this.f88385a, ", ", null, null, null, 62));
        sb.append('(');
        return androidx.camera.camera2.internal.l.t(sb, CollectionsKt.b0(this.b, ";", null, null, null, 62), ')');
    }
}
