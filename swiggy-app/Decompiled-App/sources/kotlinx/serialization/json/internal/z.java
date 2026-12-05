package kotlinx.serialization.json.internal;

import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.d2;
import kotlinx.serialization.internal.g2;
import kotlinx.serialization.internal.j2;
import kotlinx.serialization.internal.m2;

/* JADX INFO: loaded from: classes8.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Set f88697a;

    static {
        kotlin.s.b.getClass();
        kotlin.v.b.getClass();
        kotlin.o.b.getClass();
        kotlin.z.b.getClass();
        f88697a = kotlin.collections.x.U(new SerialDescriptor[]{g2.b, j2.b, d2.b, m2.b});
    }

    public static final boolean a(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return serialDescriptor.isInline() && serialDescriptor.equals(kotlinx.serialization.json.m.f88698a);
    }

    public static final boolean b(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        return serialDescriptor.isInline() && f88697a.contains(serialDescriptor);
    }
}
