package in.swiggy.klytics.model.output;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class f {

    @NotNull
    public static final e Companion = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84637a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84638c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f84639d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84640e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f84641f;

    public /* synthetic */ f(int i2, String str, String str2, String str3, long j2, String str4, long j3) {
        if (63 != (i2 & 63)) {
            a2.b(i2, 63, d.f84636a.getDescriptor());
            throw null;
        }
        this.f84637a = str;
        this.b = str2;
        this.f84638c = str3;
        this.f84639d = j2;
        this.f84640e = str4;
        this.f84641f = j3;
    }

    public f(long j2, String str, long j3) {
        this.f84637a = "1.0.0";
        this.b = "GTMEventV2";
        this.f84638c = "swiggy_consumer";
        this.f84639d = j2;
        this.f84640e = str;
        this.f84641f = j3;
    }
}
