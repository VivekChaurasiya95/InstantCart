package org.apache.commons.io.serialization;

import java.util.function.Function;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f89005a;

    public /* synthetic */ b(int i2) {
        this.f89005a = i2;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f89005a) {
            case 0:
                return new WildcardClassNameMatcher((String) obj);
            case 1:
                return ValidatingObjectInputStream.lambda$reject$1((Class) obj);
            default:
                return ValidatingObjectInputStream.lambda$accept$0((Class) obj);
        }
    }
}
