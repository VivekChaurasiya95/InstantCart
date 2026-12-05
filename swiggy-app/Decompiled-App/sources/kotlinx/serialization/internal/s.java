package kotlinx.serialization.internal;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes3.dex */
public final class s extends ClassValue {
    @Override // java.lang.ClassValue
    public final Object computeValue(Class cls) {
        cls.getClass();
        b1 b1Var = new b1();
        b1Var.f88510a = new SoftReference(null);
        return b1Var;
    }
}
