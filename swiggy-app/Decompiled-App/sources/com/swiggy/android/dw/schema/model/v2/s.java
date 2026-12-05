package com.swiggy.android.dw.schema.model.v2;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.c6;
import com.swiggy.android.dw.schema.properties.c8;
import com.swiggy.android.dw.schema.properties.d6;
import com.swiggy.android.dw.schema.properties.g6;
import com.swiggy.android.dw.schema.properties.h3;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import com.swiggy.android.dw.schema.properties.t4;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x3;
import com.swiggy.android.dw.schema.properties.x5;
import com.swiggy.android.dw.schema.properties.y6;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26099a;

    public /* synthetic */ s(int i2) {
        this.f26099a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f26099a) {
            case 0:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v2.LayoutChild", kotlin.jvm.internal.q.a(u.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(c.class), kotlin.jvm.internal.q.a(n0.class)}, new KSerializer[]{a.f25991a, l0.f26069a}, new Annotation[0]);
            case 1:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v2.LayoutChildrenProperties", kotlin.jvm.internal.q.a(w.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(f.class), kotlin.jvm.internal.q.a(q0.class)}, new KSerializer[]{d.f26012a, o0.f26079a}, new Annotation[0]);
            case 2:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v2.LayoutDataModel", kotlin.jvm.internal.q.a(y.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(i.class), kotlin.jvm.internal.q.a(t0.class)}, new KSerializer[]{g.f26025a, r0.f26098a}, new Annotation[0]);
            case 3:
                return x3.Companion.serializer();
            case 4:
                return h3.Companion.serializer();
            case 5:
                return s4.Companion.serializer();
            case 6:
                return i4.Companion.serializer();
            case 7:
                return s4.Companion.serializer();
            case 8:
                return m1.Companion.serializer();
            case 9:
                return new kotlinx.serialization.internal.e(l0.f26069a, 0);
            case 10:
                return s5.Companion.serializer();
            case 11:
                return s4.Companion.serializer();
            case 12:
                return c3.Companion.serializer();
            case 13:
                return SystemTheme._init_$_anonymous_();
            case 14:
                return c6.Companion.serializer();
            case 15:
                return x5.Companion.serializer();
            case 16:
                return Typography.Companion.serializer();
            case 17:
                return new kotlinx.serialization.internal.e(g6.f26166a, 0);
            case 18:
                return new kotlinx.serialization.internal.r0(t4.f26263a, d6.f26150a);
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                z1 z1Var = z1.f88597a;
                return new kotlinx.serialization.internal.r0(z1Var, z1Var);
            case 20:
                return j7.Companion.serializer();
            case 21:
                return x2.Companion.serializer();
            case 22:
                return y6.Companion.serializer();
            case 23:
                return b5.Companion.serializer();
            case 24:
                return c8.Companion.serializer();
            case 25:
                return c8.Companion.serializer();
            case 26:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return com.swiggy.android.dw.schema.model.v2.properties.h.Companion.serializer();
            case 28:
                return com.swiggy.android.dw.schema.properties.v0.Companion.serializer();
            default:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
        }
    }
}
