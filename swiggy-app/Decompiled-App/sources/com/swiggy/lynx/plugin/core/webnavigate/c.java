package com.swiggy.lynx.plugin.core.webnavigate;

import androidx.camera.camera2.internal.l;
import com.swiggy.lynx.model.request.f;
import defpackage.w;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.g;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@g
public final class c extends f {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f27001a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f27003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f27004e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f27005f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f27006g;

    public c(int i2, String str, Map map, boolean z, boolean z2, boolean z3, String str2, String str3) {
        if (125 != (i2 & 125)) {
            a2.b(i2, 125, a.b);
            throw null;
        }
        this.f27001a = str;
        if ((i2 & 2) == 0) {
            this.b = new HashMap();
        } else {
            this.b = map;
        }
        this.f27002c = z;
        this.f27003d = z2;
        this.f27004e = z3;
        this.f27005f = str2;
        this.f27006g = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.f27001a, cVar.f27001a) && Intrinsics.e(this.b, cVar.b) && this.f27002c == cVar.f27002c && this.f27003d == cVar.f27003d && this.f27004e == cVar.f27004e && Intrinsics.e(this.f27005f, cVar.f27005f) && Intrinsics.e(this.f27006g, cVar.f27006g);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final int hashCode() {
        int iD = androidx.activity.a.d(this.b, this.f27001a.hashCode() * 31, 31);
        boolean z = this.f27002c;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i2 = (iD + r3) * 31;
        boolean z2 = this.f27003d;
        ?? r4 = z2;
        if (z2) {
            r4 = 1;
        }
        int i3 = (i2 + r4) * 31;
        boolean z3 = this.f27004e;
        return this.f27006g.hashCode() + w.b((i3 + (z3 ? 1 : z3)) * 31, 31, this.f27005f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WebNavigateRequestPayload(url=");
        sb.append(this.f27001a);
        sb.append(", headers=");
        sb.append(this.b);
        sb.append(", openAsExternal=");
        sb.append(this.f27002c);
        sb.append(", showLoader=");
        sb.append(this.f27003d);
        sb.append(", showBack=");
        sb.append(this.f27004e);
        sb.append(", callbackUrl=");
        sb.append(this.f27005f);
        sb.append(", title=");
        return l.t(sb, this.f27006g, ')');
    }
}
