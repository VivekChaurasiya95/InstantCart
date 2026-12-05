package com.moengage.core.config;

import com.moengage.core.model.environment.MoEngageEnvironment;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@kotlinx.serialization.g
public final class w {

    @NotNull
    public static final v Companion = new v();
    public static final KSerializer[] b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MoEngageEnvironment f23978a;

    static {
        MoEngageEnvironment[] moEngageEnvironmentArrValues = MoEngageEnvironment.values();
        moEngageEnvironmentArrValues.getClass();
        b = new KSerializer[]{new kotlinx.serialization.internal.b0("com.moengage.core.model.environment.MoEngageEnvironment", moEngageEnvironmentArrValues)};
    }

    public /* synthetic */ w(int i2, MoEngageEnvironment moEngageEnvironment) {
        if (1 == (i2 & 1)) {
            this.f23978a = moEngageEnvironment;
        } else {
            a2.b(i2, 1, u.f23975a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w) && this.f23978a == ((w) obj).f23978a;
    }

    public final int hashCode() {
        return this.f23978a.hashCode();
    }

    public final String toString() {
        return "MoEngageEnvironmentConfig(environment=" + this.f23978a + ')';
    }

    public w(MoEngageEnvironment moEngageEnvironment) {
        moEngageEnvironment.getClass();
        this.f23978a = moEngageEnvironment;
    }
}
