package okio.internal;

import com.google.mlkit.vision.barcode.common.Barcode;
import java.util.ArrayList;
import okio.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e0 f88857a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f88858c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f88859d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f88860e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f88861f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f88862g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f88863h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f88864i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f88865j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Long f88866k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f88867l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Long f88868m;
    public final Integer n;
    public final Integer o;
    public final Integer p;
    public final ArrayList q;

    public /* synthetic */ i(e0 e0Var, boolean z, String str, long j2, long j3, long j4, int i2, long j5, int i3, int i4, Long l2, Long l3, Long l4, int i5) {
        this(e0Var, z, (i5 & 4) != 0 ? "" : str, (i5 & 8) != 0 ? -1L : j2, (i5 & 16) != 0 ? -1L : j3, (i5 & 32) != 0 ? -1L : j4, (i5 & 64) != 0 ? -1 : i2, (i5 & 128) != 0 ? -1L : j5, (i5 & 256) != 0 ? -1 : i3, (i5 & 512) != 0 ? -1 : i4, (i5 & 1024) != 0 ? null : l2, (i5 & Barcode.FORMAT_PDF417) != 0 ? null : l3, (i5 & 4096) != 0 ? null : l4, null, null, null);
    }

    public i(e0 e0Var, boolean z, String str, long j2, long j3, long j4, int i2, long j5, int i3, int i4, Long l2, Long l3, Long l4, Integer num, Integer num2, Integer num3) {
        e0Var.getClass();
        str.getClass();
        this.f88857a = e0Var;
        this.b = z;
        this.f88858c = str;
        this.f88859d = j2;
        this.f88860e = j3;
        this.f88861f = j4;
        this.f88862g = i2;
        this.f88863h = j5;
        this.f88864i = i3;
        this.f88865j = i4;
        this.f88866k = l2;
        this.f88867l = l3;
        this.f88868m = l4;
        this.n = num;
        this.o = num2;
        this.p = num3;
        this.q = new ArrayList();
    }
}
