package com.google.android.exoplayer2;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class x0 implements g {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final coil.request.f f19912f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19913a;
    public final v0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u0 f19914c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z0 f19915d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s0 f19916e;

    static {
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList.m();
        new s0(q0Var);
        new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f);
        z0 z0Var = z0.H;
        f19912f = new coil.request.f(17);
    }

    public x0(String str, s0 s0Var, v0 v0Var, u0 u0Var, z0 z0Var) {
        this.f19913a = str;
        this.b = v0Var;
        this.f19914c = u0Var;
        this.f19915d = z0Var;
        this.f19916e = s0Var;
    }

    public static x0 a(Uri uri) {
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        return new x0("", new s0(q0Var), uri != null ? new v0(uri, null, null, Collections.EMPTY_LIST, null, ImmutableList.m(), null) : null, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
    }

    public static x0 b(String str) {
        q0 q0Var = new q0();
        ImmutableMap.k();
        ImmutableList.m();
        List list = Collections.EMPTY_LIST;
        ImmutableList immutableListM = ImmutableList.m();
        Uri uri = str == null ? null : Uri.parse(str);
        return new x0("", new s0(q0Var), uri != null ? new v0(uri, null, null, list, null, immutableListM, null) : null, new u0(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, -3.4028235E38f, -3.4028235E38f), z0.H);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return com.google.android.exoplayer2.util.x.a(this.f19913a, x0Var.f19913a) && this.f19916e.equals(x0Var.f19916e) && com.google.android.exoplayer2.util.x.a(this.b, x0Var.b) && this.f19914c.equals(x0Var.f19914c) && com.google.android.exoplayer2.util.x.a(this.f19915d, x0Var.f19915d);
    }

    public final int hashCode() {
        int iHashCode = this.f19913a.hashCode() * 31;
        v0 v0Var = this.b;
        return this.f19915d.hashCode() + ((this.f19916e.hashCode() + ((this.f19914c.hashCode() + ((iHashCode + (v0Var != null ? v0Var.hashCode() : 0)) * 31)) * 31)) * 31);
    }
}
