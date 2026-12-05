package com.moengage.core.internal.rest;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class l extends g {

    @NotNull
    public static final k Companion = new k();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final KSerializer[] f24555f;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f24557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f24558e;

    static {
        z1 z1Var = z1.f88597a;
        f24555f = new KSerializer[]{null, null, new r0(com.facebook.appevents.j.x(z1Var), new kotlinx.serialization.internal.e(z1Var, 0)), e.Companion.serializer()};
    }

    public /* synthetic */ l(int i2, int i3, String str, Map map, e eVar) {
        if (7 != (i2 & 7)) {
            a2.b(i2, 7, j.f24554a.getDescriptor());
            throw null;
        }
        this.b = i3;
        this.f24556c = str;
        this.f24557d = map;
        if ((i2 & 8) == 0) {
            this.f24558e = null;
        } else {
            this.f24558e = eVar;
        }
    }

    public l(int i2, String str, Map map, d dVar) {
        this.b = i2;
        this.f24556c = str;
        this.f24557d = map;
        this.f24558e = dVar;
    }
}
