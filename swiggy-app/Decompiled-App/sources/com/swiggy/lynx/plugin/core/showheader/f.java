package com.swiggy.lynx.plugin.core.showheader;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@kotlinx.serialization.g
public final class f extends com.swiggy.lynx.model.request.f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f26985a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f26986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f26987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final c f26988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final i f26989f;

    public f(int i2, String str, boolean z, String str2, String str3, c cVar, i iVar) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, d.b);
            throw null;
        }
        this.f26985a = str;
        this.b = z;
        if ((i2 & 4) == 0) {
            this.f26986c = null;
        } else {
            this.f26986c = str2;
        }
        if ((i2 & 8) == 0) {
            this.f26987d = "";
        } else {
            this.f26987d = str3;
        }
        if ((i2 & 16) == 0) {
            this.f26988e = null;
        } else {
            this.f26988e = cVar;
        }
        if ((i2 & 32) == 0) {
            this.f26989f = null;
        } else {
            this.f26989f = iVar;
        }
    }

    public final String a() {
        return this.f26987d;
    }

    public final i b() {
        return this.f26989f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f26985a, fVar.f26985a) && this.b == fVar.b && Intrinsics.e(this.f26986c, fVar.f26986c) && Intrinsics.e(this.f26987d, fVar.f26987d) && Intrinsics.e(this.f26988e, fVar.f26988e) && Intrinsics.e(this.f26989f, fVar.f26989f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        int iHashCode = this.f26985a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i2 = (iHashCode + r1) * 31;
        String str = this.f26986c;
        int iHashCode2 = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f26987d;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        c cVar = this.f26988e;
        int iHashCode4 = (iHashCode3 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        i iVar = this.f26989f;
        return iHashCode4 + (iVar != null ? iVar.hashCode() : 0);
    }

    public final String toString() {
        return "ShowHeaderRequestPayload(title=" + this.f26985a + ", show=" + this.b + ", backURL=" + this.f26986c + ", titleAlignment=" + this.f26987d + ", backAlert=" + this.f26988e + ", trailingAlert=" + this.f26989f + ')';
    }
}
