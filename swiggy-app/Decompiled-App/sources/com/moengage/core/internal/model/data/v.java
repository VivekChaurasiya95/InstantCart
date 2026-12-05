package com.moengage.core.internal.model.data;

import com.moengage.core.internal.model.DataTypes;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@kotlinx.serialization.g
public final class v {

    @NotNull
    public static final u Companion = new u();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f24283f = {null, new com.moengage.core.internal.serializers.a(), DeviceAttributeType.Companion.serializer(), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24284a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceAttributeType f24285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final DataTypes f24286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f24287e;

    public /* synthetic */ v(int i2, String str, Object obj, DeviceAttributeType deviceAttributeType, long j2) {
        if (11 != (i2 & 11)) {
            a2.b(i2, 11, t.f24282a.getDescriptor());
            throw null;
        }
        this.f24284a = str;
        this.b = obj;
        if ((i2 & 4) == 0) {
            this.f24285c = null;
        } else {
            this.f24285c = deviceAttributeType;
        }
        this.f24286d = DataTypes.STRING;
        this.f24287e = j2;
    }

    public final DataTypes a() {
        return this.f24286d;
    }

    public final String b() {
        return this.f24284a;
    }

    public final Object c() {
        return this.b;
    }

    public final long d() {
        return this.f24287e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.e(this.f24284a, vVar.f24284a) && Intrinsics.e(this.b, vVar.b) && this.f24285c == vVar.f24285c && this.f24286d == vVar.f24286d && this.f24287e == vVar.f24287e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f24284a.hashCode() * 31)) * 31;
        DeviceAttributeType deviceAttributeType = this.f24285c;
        return Long.hashCode(this.f24287e) + ((this.f24286d.hashCode() + ((iHashCode + (deviceAttributeType == null ? 0 : deviceAttributeType.hashCode())) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceAttributeDataPoint(attributeName=");
        sb.append(this.f24284a);
        sb.append(", attributeValue=");
        sb.append(this.b);
        sb.append(", attributeType=");
        sb.append(this.f24285c);
        sb.append(", attributeDataType=");
        sb.append(this.f24286d);
        sb.append(", trackedTime=");
        return androidx.activity.a.n(sb, this.f24287e, ')');
    }

    public v(String str, Object obj, DeviceAttributeType deviceAttributeType, DataTypes dataTypes, long j2) {
        str.getClass();
        dataTypes.getClass();
        this.f24284a = str;
        this.b = obj;
        this.f24285c = deviceAttributeType;
        this.f24286d = dataTypes;
        this.f24287e = j2;
    }
}
