package com.moengage.core.internal.rest;

import java.util.Map;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import kotlinx.serialization.internal.r0;
import kotlinx.serialization.internal.z1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class o extends g {

    @NotNull
    public static final n Companion = new n();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final KSerializer[] f24560d;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f24561c;

    static {
        z1 z1Var = z1.f88597a;
        f24560d = new KSerializer[]{null, new r0(com.facebook.appevents.j.x(z1Var), new kotlinx.serialization.internal.e(z1Var, 0))};
    }

    public /* synthetic */ o(int i2, String str, Map map) {
        if (3 != (i2 & 3)) {
            a2.b(i2, 3, m.f24559a.getDescriptor());
            throw null;
        }
        this.b = str;
        this.f24561c = map;
    }

    public o(String str, Map map) {
        this.b = str;
        this.f24561c = map;
    }
}
