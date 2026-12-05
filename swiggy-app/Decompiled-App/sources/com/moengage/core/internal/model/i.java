package com.moengage.core.internal.model;

import kotlinx.serialization.internal.a2;
import kotlinx.serialization.json.z;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class i {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24340a;
    public final z b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24341c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f24342d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24343e;

    public i(int i2, String str, z zVar, long j2, boolean z) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, g.f24339a.getDescriptor());
            throw null;
        }
        this.f24340a = str;
        this.b = zVar;
        String string = com.moengage.analytics.internal.events.d.b(str, zVar).toString();
        this.f24341c = string;
        if ((i2 & 4) == 0) {
            this.f24342d = System.currentTimeMillis();
        } else {
            this.f24342d = j2;
        }
        if ((i2 & 8) == 0) {
            this.f24343e = new com.moengage.core.internal.j().e(string);
        } else {
            this.f24343e = z;
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Event(name='");
        sb.append(this.f24340a);
        sb.append("', attributes=");
        sb.append(this.b);
        sb.append(", dataPoint='");
        sb.append(this.f24341c);
        sb.append("', time=");
        sb.append(this.f24342d);
        sb.append(", isInteractiveEvent=");
        return androidx.camera.camera2.internal.l.x(sb, this.f24343e, ')');
    }

    public i(String str, z zVar) {
        str.getClass();
        this.f24340a = str;
        this.b = zVar;
        String string = com.moengage.analytics.internal.events.d.b(str, zVar).toString();
        this.f24341c = string;
        this.f24342d = System.currentTimeMillis();
        this.f24343e = new com.moengage.core.internal.j().e(string);
    }
}
