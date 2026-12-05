package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes3.dex */
public final class t extends d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f88701a;
    public final SerialDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f88702c;

    public t(Object obj, boolean z, SerialDescriptor serialDescriptor) {
        obj.getClass();
        this.f88701a = z;
        this.b = serialDescriptor;
        this.f88702c = obj.toString();
        if (serialDescriptor == null || serialDescriptor.isInline()) {
            return;
        }
        com.google.gson.internal.c.t("Failed requirement.");
        throw null;
    }

    @Override // kotlinx.serialization.json.d0
    public final String a() {
        return this.f88702c;
    }

    @Override // kotlinx.serialization.json.d0
    public final boolean b() {
        return this.f88701a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || t.class != obj.getClass()) {
            return false;
        }
        t tVar = (t) obj;
        return this.f88701a == tVar.f88701a && Intrinsics.e(this.f88702c, tVar.f88702c);
    }

    public final int hashCode() {
        return this.f88702c.hashCode() + (Boolean.hashCode(this.f88701a) * 31);
    }

    @Override // kotlinx.serialization.json.d0
    public final String toString() {
        boolean z = this.f88701a;
        String str = this.f88702c;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        kotlinx.serialization.json.internal.a0.a(sb, str);
        return sb.toString();
    }
}
