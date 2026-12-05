package com.moengage.core.internal.model;

import com.moengage.core.model.data.UserAttributeLevel;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f24216e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24217a;
    public final Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AttributeType f24218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final UserAttributeLevel f24219d;

    static {
        com.moengage.core.internal.serializers.a aVar = new com.moengage.core.internal.serializers.a();
        AttributeType[] attributeTypeArrValues = AttributeType.values();
        attributeTypeArrValues.getClass();
        f24216e = new KSerializer[]{null, aVar, new b0("com.moengage.core.internal.model.AttributeType", attributeTypeArrValues), UserAttributeLevel.Companion.serializer()};
    }

    public /* synthetic */ d(int i2, String str, Object obj, AttributeType attributeType, UserAttributeLevel userAttributeLevel) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, b.f24212a.getDescriptor());
            throw null;
        }
        this.f24217a = str;
        this.b = obj;
        this.f24218c = attributeType;
        if ((i2 & 8) == 0) {
            this.f24219d = UserAttributeLevel.PROJECT;
        } else {
            this.f24219d = userAttributeLevel;
        }
    }

    public static d a(d dVar, Object obj) {
        String str = dVar.f24217a;
        AttributeType attributeType = dVar.f24218c;
        UserAttributeLevel userAttributeLevel = dVar.f24219d;
        dVar.getClass();
        str.getClass();
        obj.getClass();
        attributeType.getClass();
        userAttributeLevel.getClass();
        return new d(str, obj, attributeType, userAttributeLevel);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f24217a, dVar.f24217a) && Intrinsics.e(this.b, dVar.b) && this.f24218c == dVar.f24218c && this.f24219d == dVar.f24219d;
    }

    public final int hashCode() {
        return this.f24219d.hashCode() + ((this.f24218c.hashCode() + ((this.b.hashCode() + (this.f24217a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder("Attribute(name='");
        sb.append(this.f24217a);
        sb.append("', value=");
        Object obj = this.b;
        if (obj instanceof float[]) {
            string = Arrays.toString((float[]) obj);
            string.getClass();
        } else if (obj instanceof int[]) {
            string = Arrays.toString((int[]) obj);
            string.getClass();
        } else if (obj instanceof short[]) {
            string = Arrays.toString((short[]) obj);
            string.getClass();
        } else if (obj instanceof double[]) {
            string = Arrays.toString((double[]) obj);
            string.getClass();
        } else if (obj instanceof long[]) {
            string = Arrays.toString((long[]) obj);
            string.getClass();
        } else if (obj instanceof Object[]) {
            string = Arrays.toString((Object[]) obj);
            string.getClass();
        } else {
            string = obj.toString();
        }
        sb.append(string);
        sb.append(", attributeType=");
        sb.append(this.f24218c);
        sb.append(", attributeLevel=");
        sb.append(this.f24219d);
        sb.append(')');
        return sb.toString();
    }

    public d(String str, Object obj, AttributeType attributeType, UserAttributeLevel userAttributeLevel) {
        str.getClass();
        obj.getClass();
        attributeType.getClass();
        userAttributeLevel.getClass();
        this.f24217a = str;
        this.b = obj;
        this.f24218c = attributeType;
        this.f24219d = userAttributeLevel;
    }

    public /* synthetic */ d(String str, Object obj, AttributeType attributeType) {
        this(str, obj, attributeType, UserAttributeLevel.PROJECT);
    }
}
