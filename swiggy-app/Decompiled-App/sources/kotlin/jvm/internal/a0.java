package kotlin.jvm.internal;

import java.util.List;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 implements kotlin.reflect.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    public static final y f87431e = new y(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final kotlin.reflect.d f87432a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kotlin.reflect.l f87433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f87434d;

    public a0(kotlin.reflect.d dVar, List list, kotlin.reflect.l lVar, int i2) {
        dVar.getClass();
        list.getClass();
        this.f87432a = dVar;
        this.b = list;
        this.f87433c = lVar;
        this.f87434d = i2;
    }

    @Override // kotlin.reflect.l
    public final List a() {
        return this.b;
    }

    @Override // kotlin.reflect.l
    public final boolean b() {
        return (this.f87434d & 1) != 0;
    }

    @Override // kotlin.reflect.l
    public final kotlin.reflect.d c() {
        return this.f87432a;
    }

    public final String d(boolean z) {
        String name;
        kotlin.reflect.d dVar = this.f87432a;
        kotlin.reflect.c cVar = dVar instanceof kotlin.reflect.c ? (kotlin.reflect.c) dVar : null;
        Class clsU = cVar != null ? com.facebook.appevents.internal.e.u(cVar) : null;
        if (clsU == null) {
            name = dVar.toString();
        } else if ((this.f87434d & 4) != 0) {
            name = "kotlin.Nothing";
        } else if (!clsU.isArray()) {
            name = (z && clsU.isPrimitive()) ? com.facebook.appevents.internal.e.v((kotlin.reflect.c) dVar).getName() : clsU.getName();
        } else if (clsU.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsU.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsU.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsU.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsU.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsU.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsU.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsU.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        List list = this.b;
        String strM = defpackage.w.m(name, list.isEmpty() ? "" : CollectionsKt.b0(list, ", ", "<", ">", new io.ktor.client.b(this), 24), b() ? "?" : "");
        kotlin.reflect.l lVar = this.f87433c;
        if (lVar instanceof a0) {
            String strD = ((a0) lVar).d(true);
            if (!strD.equals(strM)) {
                if (strD.equals(strM.concat("?"))) {
                    return strM.concat("!");
                }
                return "(" + strM + ".." + strD + ')';
            }
        }
        return strM;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f87432a, a0Var.f87432a) && Intrinsics.e(this.b, a0Var.b) && Intrinsics.e(this.f87433c, a0Var.f87433c) && this.f87434d == a0Var.f87434d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f87434d) + androidx.camera.camera2.internal.l.d(this.f87432a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return d(false).concat(" (Kotlin reflection is not available)");
    }
}
