package androidx.compose.ui.text.font;

import com.google.mlkit.common.MlKitException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class t implements Comparable {
    public static final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f8449c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f8450d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final t f8451e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final t f8452f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final t f8453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final t f8454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final t f8455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final t f8456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final t f8457k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final t f8458l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final List f8459m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8460a;

    static {
        t tVar = new t(100);
        t tVar2 = new t(200);
        t tVar3 = new t(MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        t tVar4 = new t(in.swiggy.android.tejas.r.ERROR_CODE_BAD_REQUEST);
        b = tVar4;
        t tVar5 = new t(500);
        f8449c = tVar5;
        t tVar6 = new t(600);
        f8450d = tVar6;
        t tVar7 = new t(700);
        t tVar8 = new t(800);
        t tVar9 = new t(900);
        f8451e = tVar9;
        f8452f = tVar3;
        f8453g = tVar4;
        f8454h = tVar5;
        f8455i = tVar6;
        f8456j = tVar7;
        f8457k = tVar8;
        f8458l = tVar9;
        f8459m = kotlin.collections.a0.j(tVar, tVar2, tVar3, tVar4, tVar5, tVar6, tVar7, tVar8, tVar9);
    }

    public t(int i2) {
        this.f8460a = i2;
        boolean z = false;
        if (1 <= i2 && i2 < 1001) {
            z = true;
        }
        if (z) {
            return;
        }
        androidx.compose.ui.text.internal.a.a("Font weight can be in range [1, 1000]. Current value: " + i2);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(t tVar) {
        return Intrinsics.f(this.f8460a, tVar.f8460a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return this.f8460a == ((t) obj).f8460a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8460a;
    }

    public final String toString() {
        return defpackage.w.o(new StringBuilder("FontWeight(weight="), this.f8460a, ')');
    }
}
