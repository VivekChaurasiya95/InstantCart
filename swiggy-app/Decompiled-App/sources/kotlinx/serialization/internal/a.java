package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.encoding.Decoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a implements KSerializer {
    public abstract Object a();

    public abstract int b(Object obj);

    public abstract Iterator c(Object obj);

    public abstract int d(Object obj);

    @Override // kotlinx.serialization.b
    public Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    public final Object e(Decoder decoder) {
        Object objA = a();
        int iB = b(objA);
        kotlinx.serialization.encoding.a aVarB = decoder.b(getDescriptor());
        while (true) {
            int iO = aVarB.o(getDescriptor());
            if (iO == -1) {
                aVarB.c(getDescriptor());
                return h(objA);
            }
            f(aVarB, iO + iB, objA);
        }
    }

    public abstract void f(kotlinx.serialization.encoding.a aVar, int i2, Object obj);

    public abstract Object g(Object obj);

    public abstract Object h(Object obj);
}
