package com.moengage.core.internal.model.database.entity.analytics;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final KSerializer[] f24312e = {null, null, new kotlinx.serialization.internal.e(a.f24302a, 0), null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24313a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f24314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24315d;

    public f(int i2, String str, String str2, List list, long j2) {
        if (11 != (i2 & 11)) {
            a2.b(i2, 11, d.f24311a.getDescriptor());
            throw null;
        }
        this.f24313a = str;
        this.b = str2;
        if ((i2 & 4) == 0) {
            this.f24314c = EmptyList.f87280a;
        } else {
            this.f24314c = list;
        }
        this.f24315d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f24313a, fVar.f24313a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f24314c, fVar.f24314c) && this.f24315d == fVar.f24315d;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24315d) + l.d(w.b(this.f24313a.hashCode() * 31, 31, this.b), 31, this.f24314c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UserSessionEntity(sessionId=");
        sb.append(this.f24313a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", source=");
        sb.append(this.f24314c);
        sb.append(", lastInteractionTime=");
        return androidx.activity.a.n(sb, this.f24315d, ')');
    }

    public f(String str, String str2, List list, long j2) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.f24313a = str;
        this.b = str2;
        this.f24314c = list;
        this.f24315d = j2;
    }
}
