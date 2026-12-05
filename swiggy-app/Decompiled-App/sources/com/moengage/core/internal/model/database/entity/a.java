package com.moengage.core.internal.model.database.entity;

import androidx.camera.camera2.internal.l;
import com.moengage.core.model.data.UserAttributeLevel;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24298a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f24299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UserAttributeLevel f24301e;

    public a(String str, String str2, long j2, String str3, UserAttributeLevel userAttributeLevel) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        userAttributeLevel.getClass();
        this.f24298a = str;
        this.b = str2;
        this.f24299c = j2;
        this.f24300d = str3;
        this.f24301e = userAttributeLevel;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f24298a, aVar.f24298a) && Intrinsics.e(this.b, aVar.b) && this.f24299c == aVar.f24299c && Intrinsics.e(this.f24300d, aVar.f24300d) && this.f24301e == aVar.f24301e;
    }

    public final int hashCode() {
        return this.f24301e.hashCode() + w.b(l.c(w.b(this.f24298a.hashCode() * 31, 31, this.b), 31, this.f24299c), 31, this.f24300d);
    }

    public final String toString() {
        return "AttributeEntity(name=" + this.f24298a + ", value=" + this.b + ", lastTrackedTime=" + this.f24299c + ", dataType=" + this.f24300d + ", attributeLevel=" + this.f24301e + ')';
    }
}
