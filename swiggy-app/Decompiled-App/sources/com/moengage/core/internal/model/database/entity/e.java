package com.moengage.core.internal.model.database.entity;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24324a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24325c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24326d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f24327e;

    public e(int i2, long j2, String str, String str2, String str3) {
        androidx.compose.ui.unit.a.u(str, str2, str3);
        this.f24324a = str;
        this.b = str2;
        this.f24325c = str3;
        this.f24326d = j2;
        this.f24327e = i2;
    }

    public final String a() {
        return this.f24325c;
    }

    public final String b() {
        return this.f24324a;
    }

    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.f24327e;
    }

    public final long e() {
        return this.f24326d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f24324a, eVar.f24324a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f24325c, eVar.f24325c) && this.f24326d == eVar.f24326d && this.f24327e == eVar.f24327e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24327e) + l.c(w.b(w.b(this.f24324a.hashCode() * 31, 31, this.b), 31, this.f24325c), 31, this.f24326d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceAttributeEntity(attributeName=");
        sb.append(this.f24324a);
        sb.append(", attributeValue=");
        sb.append(this.b);
        sb.append(", attributeDataType=");
        sb.append(this.f24325c);
        sb.append(", trackedTime=");
        sb.append(this.f24326d);
        sb.append(", syncStatus=");
        return w.o(sb, this.f24327e, ')');
    }
}
