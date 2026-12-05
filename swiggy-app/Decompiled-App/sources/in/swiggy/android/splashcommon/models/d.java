package in.swiggy.android.splashcommon.models;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@kotlinx.serialization.g
public final class d {

    @NotNull
    public static final c Companion = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Lazy[] f64524h = {null, null, null, null, null, null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new in.swiggy.android.searchresults.aisearchloader.b(4))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f64525a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f64526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f64527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f64528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f64529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f64530g;

    public d(int i2, String str, String str2, long j2, long j3, boolean z, int i3, List list) {
        if ((i2 & 1) == 0) {
            this.f64525a = "";
        } else {
            this.f64525a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = "";
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.f64526c = 0L;
        } else {
            this.f64526c = j2;
        }
        if ((i2 & 8) == 0) {
            this.f64527d = 0L;
        } else {
            this.f64527d = j3;
        }
        if ((i2 & 16) == 0) {
            this.f64528e = false;
        } else {
            this.f64528e = z;
        }
        if ((i2 & 32) == 0) {
            this.f64529f = -1;
        } else {
            this.f64529f = i3;
        }
        if ((i2 & 64) == 0) {
            this.f64530g = EmptyList.f87280a;
        } else {
            this.f64530g = list;
        }
    }

    public final boolean a() {
        return this.f64528e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Intrinsics.e(this.f64525a, dVar.f64525a) && Intrinsics.e(this.b, dVar.b) && this.f64526c == dVar.f64526c && this.f64527d == dVar.f64527d && this.f64528e == dVar.f64528e && this.f64529f == dVar.f64529f && Intrinsics.e(this.f64530g, dVar.f64530g);
    }

    public final int hashCode() {
        return this.f64530g.hashCode() + l.b(this.f64529f, w.c(l.c(l.c(w.b(this.f64525a.hashCode() * 31, 31, this.b), 31, this.f64526c), 31, this.f64527d), 31, this.f64528e), 31);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SplashConfig(assetId=", this.f64525a, ", assetType=", this.b, ", endDate=");
        sbW.append(this.f64526c);
        l.C(this.f64527d, ", startDate=", ", isEnabled=", sbW);
        com.swiggy.gandalf.widgets.v2.h.C(sbW, this.f64528e, ", holdTime=", this.f64529f, ", splashScreens=");
        return a1.m(sbW, this.f64530g, ")");
    }

    public d() {
        EmptyList emptyList = EmptyList.f87280a;
        emptyList.getClass();
        this.f64525a = "";
        this.b = "";
        this.f64526c = 0L;
        this.f64527d = 0L;
        this.f64528e = false;
        this.f64529f = -1;
        this.f64530g = emptyList;
    }
}
