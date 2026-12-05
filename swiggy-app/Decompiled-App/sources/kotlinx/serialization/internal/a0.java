package kotlinx.serialization.internal;

import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 extends l1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.serialization.descriptors.i f88503l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Lazy f88504m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(String str, int i2) {
        super(str, null, i2);
        str.getClass();
        this.f88503l = kotlinx.serialization.descriptors.i.b;
        this.f88504m = LazyKt.lazy(new com.moengage.analytics.internal.events.c(i2, str, this));
    }

    @Override // kotlinx.serialization.internal.l1, kotlinx.serialization.descriptors.SerialDescriptor
    public final com.facebook.appevents.internal.e d() {
        return this.f88503l;
    }

    @Override // kotlinx.serialization.internal.l1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.d() == kotlinx.serialization.descriptors.i.b && Intrinsics.e(this.f88543a, serialDescriptor.i()) && Intrinsics.e(j1.a(this), j1.a(serialDescriptor));
    }

    @Override // kotlinx.serialization.internal.l1, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor h(int i2) {
        return ((SerialDescriptor[]) this.f88504m.getF87262a())[i2];
    }

    @Override // kotlinx.serialization.internal.l1
    public final int hashCode() {
        int iHashCode = this.f88543a.hashCode();
        Iterator it = new kotlin.collections.v(this, 2).iterator();
        int iHashCode2 = 1;
        while (true) {
            kotlin.p pVar = (kotlin.p) it;
            if (!pVar.hasNext()) {
                return (iHashCode * 31) + iHashCode2;
            }
            int i2 = iHashCode2 * 31;
            String str = (String) pVar.next();
            iHashCode2 = i2 + (str != null ? str.hashCode() : 0);
        }
    }

    @Override // kotlinx.serialization.internal.l1
    public final String toString() {
        return CollectionsKt.b0(new kotlin.collections.v(this, 2), ", ", androidx.camera.camera2.internal.l.t(new StringBuilder(), this.f88543a, '('), ")", null, 56);
    }
}
