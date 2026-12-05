package com.mixpanel.android.sessionreplay.utils;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@g
public final class e {

    @NotNull
    public static final d Companion = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final KSerializer[] f23827g = {new kotlinx.serialization.internal.e(com.mixpanel.android.sessionreplay.models.g.f23666a, 0), null, null, null, null, null};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f23828a;
    public final double b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f23829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f23830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f23831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f23832f;

    public /* synthetic */ e(int i2, List list, double d2, int i3, String str, int i4, double d3) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, c.f23826a.getDescriptor());
            throw null;
        }
        this.f23828a = list;
        this.b = d2;
        this.f23829c = i3;
        this.f23830d = str;
        this.f23831e = i4;
        this.f23832f = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f23828a, eVar.f23828a) && Double.compare(this.b, eVar.b) == 0 && this.f23829c == eVar.f23829c && Intrinsics.e(this.f23830d, eVar.f23830d) && this.f23831e == eVar.f23831e && Double.compare(this.f23832f, eVar.f23832f) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f23832f) + l.b(this.f23831e, w.b(l.b(this.f23829c, a1.b(this.b, this.f23828a.hashCode() * 31, 31), 31), 31, this.f23830d), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PayloadInfo(sessionEvents=");
        sb.append(this.f23828a);
        sb.append(", batchStartTime=");
        sb.append(this.b);
        sb.append(", seq=");
        sb.append(this.f23829c);
        sb.append(", replayId=");
        sb.append(this.f23830d);
        sb.append(", replayLengthMs=");
        sb.append(this.f23831e);
        sb.append(", replayStartTime=");
        return com.airbnb.lottie.compose.a.p(sb, this.f23832f, ")");
    }

    public e(List list, double d2, int i2, String str, int i3, double d3) {
        str.getClass();
        this.f23828a = list;
        this.b = d2;
        this.f23829c = i2;
        this.f23830d = str;
        this.f23831e = i3;
        this.f23832f = d3;
    }
}
