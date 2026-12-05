package androidx.compose.runtime;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class w0 implements kotlin.coroutines.h {
    public static final /* synthetic */ w0 b = new w0(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0 f6820c = new w0(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w0 f6821d = new w0(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w0 f6822e = new w0(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w0 f6823f = new w0(4);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6824a;

    public /* synthetic */ w0(int i2) {
        this.f6824a = i2;
    }

    public boolean a(Object obj, Object obj2) {
        switch (this.f6824a) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return Intrinsics.e(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f6824a) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            case 5:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 6:
                return "Empty";
        }
    }
}
