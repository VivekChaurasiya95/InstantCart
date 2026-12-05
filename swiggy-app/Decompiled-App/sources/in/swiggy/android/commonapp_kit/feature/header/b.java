package in.swiggy.android.commonapp_kit.feature.header;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.header.model.a f31834a;

    public b(in.swiggy.android.tejas.feature.header.model.a aVar) {
        this.f31834a = aVar;
    }

    @Override // in.swiggy.android.commonapp_kit.feature.header.g
    public final in.swiggy.android.tejas.feature.header.model.a a() {
        return this.f31834a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && Intrinsics.e(this.f31834a, ((b) obj).f31834a);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.feature.header.model.a aVar = this.f31834a;
        if (aVar == null) {
            return 0;
        }
        return aVar.hashCode();
    }

    public final String toString() {
        return "Default(account=" + this.f31834a + ")";
    }
}
