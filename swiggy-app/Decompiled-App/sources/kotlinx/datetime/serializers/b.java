package kotlinx.datetime.serializers;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.q;
import kotlinx.datetime.v;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes8.dex */
public final class b extends kotlinx.serialization.internal.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f88415a = new b();
    public static final Lazy b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new v(13));

    @Override // kotlinx.serialization.internal.b
    public final kotlinx.serialization.b a(kotlinx.serialization.encoding.a aVar, String str) {
        return ((kotlinx.serialization.f) b.getF87262a()).a(aVar, str);
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlinx.serialization.h b(Encoder encoder, Object obj) {
        kotlinx.datetime.j jVar = (kotlinx.datetime.j) obj;
        jVar.getClass();
        return ((kotlinx.serialization.f) b.getF87262a()).b(encoder, jVar);
    }

    @Override // kotlinx.serialization.internal.b
    public final kotlin.reflect.c c() {
        return q.a(kotlinx.datetime.j.class);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return ((kotlinx.serialization.f) b.getF87262a()).getDescriptor();
    }
}
