package org.apache.commons.io.output;

import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements IOFunction, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f88997a;
    public final /* synthetic */ Appendable b;

    public /* synthetic */ b(Appendable appendable, int i2) {
        this.f88997a = i2;
        this.b = appendable;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f88997a) {
            case 0:
                return this.b.append(((Character) obj).charValue());
            default:
                return this.b.append((CharSequence) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.b.append((CharSequence) obj, iIntValue, iIntValue2);
    }
}
