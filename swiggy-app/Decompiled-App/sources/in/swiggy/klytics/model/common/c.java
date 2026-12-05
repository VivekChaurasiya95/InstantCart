package in.swiggy.klytics.model.common;

import kotlinx.serialization.internal.a2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@kotlinx.serialization.g
public final class c {

    @NotNull
    public static final b Companion = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f84598a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f84599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f84600d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f84601e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f84602f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f84603g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f84604h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f84605i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f84606j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Double f84607k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Double f84608l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f84609m;
    public final String n;
    public final String o;

    public /* synthetic */ c(int i2, String str, int i3, String str2, long j2, String str3, String str4, long j3, String str5, String str6, String str7, Double d2, Double d3, boolean z, String str8, String str9) {
        if (23935 != (i2 & 23935)) {
            a2.b(i2, 23935, a.f84597a.getDescriptor());
            throw null;
        }
        this.f84598a = str;
        this.b = i3;
        this.f84599c = str2;
        this.f84600d = j2;
        this.f84601e = str3;
        this.f84602f = str4;
        this.f84603g = j3;
        if ((i2 & 128) == 0) {
            this.f84604h = null;
        } else {
            this.f84604h = str5;
        }
        this.f84605i = str6;
        if ((i2 & 512) == 0) {
            this.f84606j = null;
        } else {
            this.f84606j = str7;
        }
        this.f84607k = d2;
        this.f84608l = d3;
        this.f84609m = z;
        if ((i2 & 8192) == 0) {
            this.n = null;
        } else {
            this.n = str8;
        }
        this.o = str9;
    }

    public c(String str, int i2, String str2, long j2, String str3, String str4, long j3, String str5, String str6, String str7, Double d2, Double d3, boolean z, String str8, String str9) {
        str2.getClass();
        this.f84598a = str;
        this.b = i2;
        this.f84599c = str2;
        this.f84600d = j2;
        this.f84601e = str3;
        this.f84602f = str4;
        this.f84603g = j3;
        this.f84604h = str5;
        this.f84605i = str6;
        this.f84606j = str7;
        this.f84607k = d2;
        this.f84608l = d3;
        this.f84609m = z;
        this.n = str8;
        this.o = str9;
    }
}
