package androidx.compose.ui.layout;

import java.io.Serializable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7715a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final t f7716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f7717d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f7718e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Serializable f7719f;

    /* JADX WARN: Multi-variable type inference failed */
    public u(u[] uVarArr) {
        this.f7715a = 0;
        this.f7719f = uVarArr;
        int length = uVarArr.length;
        final t[] tVarArr = new t[length];
        for (int i2 = 0; i2 < length; i2++) {
            tVarArr[i2] = ((u[]) this.f7719f)[i2].b();
        }
        this.b = new t(1, new Function2<s1, Float, Float>() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$maxOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(f0.d((s1) obj, true, tVarArr, ((Number) obj2).floatValue()));
            }
        });
        int length2 = ((u[]) this.f7719f).length;
        final t[] tVarArr2 = new t[length2];
        for (int i3 = 0; i3 < length2; i3++) {
            tVarArr2[i3] = ((u[]) this.f7719f)[i3].d();
        }
        this.f7716c = new t(0, new Function2<s1, Float, Float>() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$maxOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(f0.d((s1) obj, true, tVarArr2, ((Number) obj2).floatValue()));
            }
        });
        int length3 = ((u[]) this.f7719f).length;
        final t[] tVarArr3 = new t[length3];
        for (int i4 = 0; i4 < length3; i4++) {
            tVarArr3[i4] = ((u[]) this.f7719f)[i4].c();
        }
        this.f7717d = new t(1, new Function2<s1, Float, Float>() { // from class: androidx.compose.ui.layout.VerticalRuler$Companion$minOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(f0.d((s1) obj, false, tVarArr3, ((Number) obj2).floatValue()));
            }
        });
        int length4 = ((u[]) this.f7719f).length;
        final t[] tVarArr4 = new t[length4];
        for (int i5 = 0; i5 < length4; i5++) {
            tVarArr4[i5] = ((u[]) this.f7719f)[i5].a();
        }
        this.f7718e = new t(0, new Function2<s1, Float, Float>() { // from class: androidx.compose.ui.layout.HorizontalRuler$Companion$minOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Float.valueOf(f0.d((s1) obj, false, tVarArr4, ((Number) obj2).floatValue()));
            }
        });
    }

    public final t a() {
        int i2 = this.f7715a;
        return this.f7718e;
    }

    public final t b() {
        int i2 = this.f7715a;
        return this.b;
    }

    public final t c() {
        int i2 = this.f7715a;
        return this.f7717d;
    }

    public final t d() {
        int i2 = this.f7715a;
        return this.f7716c;
    }

    public final String toString() {
        int i2 = this.f7715a;
        Object obj = this.f7719f;
        switch (i2) {
            case 0:
                return kotlin.collections.x.F((u[]) obj, null, 57);
            default:
                return defpackage.w.e(')', "RectRulers(", (String) obj);
        }
    }

    public u(String str) {
        this.f7715a = 1;
        this.f7719f = str;
        this.b = new t(1, null);
        this.f7716c = new t(0, null);
        this.f7717d = new t(1, null);
        this.f7718e = new t(0, null);
    }
}
