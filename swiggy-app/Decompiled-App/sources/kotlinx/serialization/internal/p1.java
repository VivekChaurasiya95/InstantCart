package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: loaded from: classes3.dex */
public abstract class p1 extends t {
    public final o1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(KSerializer kSerializer) {
        super(kSerializer);
        kSerializer.getClass();
        this.b = new o1(kSerializer.getDescriptor());
    }

    @Override // kotlinx.serialization.internal.a
    public final Object a() {
        return (n1) g(j());
    }

    @Override // kotlinx.serialization.internal.a
    public final int b(Object obj) {
        n1 n1Var = (n1) obj;
        n1Var.getClass();
        return n1Var.d();
    }

    @Override // kotlinx.serialization.internal.a
    public final Iterator c(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // kotlinx.serialization.internal.a, kotlinx.serialization.b
    public final Object deserialize(Decoder decoder) {
        return e(decoder);
    }

    @Override // kotlinx.serialization.h, kotlinx.serialization.b
    public final SerialDescriptor getDescriptor() {
        return this.b;
    }

    @Override // kotlinx.serialization.internal.a
    public final Object h(Object obj) {
        n1 n1Var = (n1) obj;
        n1Var.getClass();
        return n1Var.a();
    }

    @Override // kotlinx.serialization.internal.t
    public final void i(int i2, Object obj, Object obj2) {
        ((n1) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    public abstract Object j();

    public abstract void k(kotlinx.serialization.encoding.b bVar, Object obj, int i2);

    @Override // kotlinx.serialization.internal.t, kotlinx.serialization.h
    public final void serialize(Encoder encoder, Object obj) {
        int iD = d(obj);
        o1 o1Var = this.b;
        kotlinx.serialization.encoding.b bVarD = encoder.D(o1Var);
        k(bVarD, obj, iD);
        bVarD.c(o1Var);
    }
}
