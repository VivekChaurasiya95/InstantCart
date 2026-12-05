package kotlinx.serialization.internal;

import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a1 extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final KSerializer f88505a;
    public final KSerializer b;

    public a1(KSerializer kSerializer, KSerializer kSerializer2) {
        this.f88505a = kSerializer;
        this.b = kSerializer2;
    }

    @Override // kotlinx.serialization.internal.a
    public final void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj) {
        Map map = (Map) obj;
        map.getClass();
        Object objX = aVar.x(getDescriptor(), i2, this.f88505a, null);
        int iO = aVar.o(getDescriptor());
        if (iO != i2 + 1) {
            kotlinx.io.a.q(defpackage.w.g(i2, iO, "Value must follow key in a map, index for key: ", ", returned index for value: "));
            return;
        }
        boolean zContainsKey = map.containsKey(objX);
        KSerializer kSerializer = this.b;
        map.put(objX, (!zContainsKey || (kSerializer.getDescriptor().d() instanceof kotlinx.serialization.descriptors.f)) ? aVar.x(getDescriptor(), iO, kSerializer, null) : aVar.x(getDescriptor(), iO, kSerializer, kotlin.collections.p0.d(map, objX)));
    }

    @Override // kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        d(obj);
        SerialDescriptor descriptor = getDescriptor();
        kotlinx.serialization.encoding.b bVarD = encoder.D(descriptor);
        Iterator itC = c(obj);
        int i2 = 0;
        while (itC.hasNext()) {
            Map.Entry entry = (Map.Entry) itC.next();
            Object key = entry.getKey();
            Object value = entry.getValue();
            int i3 = i2 + 1;
            bVarD.C(getDescriptor(), i2, this.f88505a, key);
            i2 += 2;
            bVarD.C(getDescriptor(), i3, this.b, value);
        }
        bVarD.c(descriptor);
    }
}
