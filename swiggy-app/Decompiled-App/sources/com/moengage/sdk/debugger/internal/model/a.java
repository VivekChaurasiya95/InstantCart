package com.moengage.sdk.debugger.internal.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24864a;
    public final DebuggerStatus b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24865c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24866d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24867e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24868f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24869g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f24870h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24871i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f24872j;

    public a(String str, DebuggerStatus debuggerStatus, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        str.getClass();
        debuggerStatus.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        androidx.compose.ui.unit.a.D(str5, str6, str7, str8);
        this.f24864a = str;
        this.b = debuggerStatus;
        this.f24865c = str2;
        this.f24866d = str3;
        this.f24867e = str4;
        this.f24868f = str5;
        this.f24869g = str6;
        this.f24870h = str7;
        this.f24871i = str8;
        this.f24872j = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.f24864a, aVar.f24864a) && this.b == aVar.b && Intrinsics.e(this.f24865c, aVar.f24865c) && Intrinsics.e(this.f24866d, aVar.f24866d) && Intrinsics.e(this.f24867e, aVar.f24867e) && Intrinsics.e(this.f24868f, aVar.f24868f) && Intrinsics.e(this.f24869g, aVar.f24869g) && Intrinsics.e(this.f24870h, aVar.f24870h) && Intrinsics.e(this.f24871i, aVar.f24871i) && this.f24872j.equals(aVar.f24872j);
    }

    public final int hashCode() {
        return this.f24872j.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(w.b((this.b.hashCode() + (this.f24864a.hashCode() * 31)) * 31, 31, this.f24865c), 31, this.f24866d), 31, this.f24867e), 31, this.f24868f), 31, this.f24869g), 31, this.f24870h), 31, this.f24871i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DebuggerInfo(subject=");
        sb.append(this.f24864a);
        sb.append(", debuggerStatus=");
        sb.append(this.b);
        sb.append(", logLevel=");
        sb.append(this.f24865c);
        sb.append(", startTime=");
        sb.append(this.f24866d);
        sb.append(", endTime=");
        sb.append(this.f24867e);
        sb.append(", workspaceId=");
        sb.append(this.f24868f);
        sb.append(", environment=");
        sb.append(this.f24869g);
        sb.append(", deviceId=");
        sb.append(this.f24870h);
        sb.append(", uniqueId=");
        sb.append(this.f24871i);
        sb.append(", timeZone=");
        return l.t(sb, this.f24872j, ')');
    }
}
