package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.model.v2.m1;
import com.swiggy.android.dw.schema.properties.Icon;
import com.swiggy.android.dw.schema.properties.Typography;
import com.swiggy.android.dw.schema.properties.b5;
import com.swiggy.android.dw.schema.properties.c3;
import com.swiggy.android.dw.schema.properties.g2;
import com.swiggy.android.dw.schema.properties.g6;
import com.swiggy.android.dw.schema.properties.j7;
import com.swiggy.android.dw.schema.properties.k8;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.s5;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.y6;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r0 implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25950a;

    public /* synthetic */ r0(int i2) {
        this.f25950a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25950a) {
            case 0:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 1:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 2:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 3:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 4:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 5:
                return s5.Companion.serializer();
            case 6:
                return s4.Companion.serializer();
            case 7:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 8:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 9:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 10:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 11:
                return Typography.Companion.serializer();
            case 12:
                return new kotlinx.serialization.internal.e(g6.f26166a, 0);
            case 13:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 14:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 15:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 16:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 17:
                return j7.Companion.serializer();
            case 18:
                return x2.Companion.serializer();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return y6.Companion.serializer();
            case 20:
                return b5.Companion.serializer();
            case 21:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v1.ViewDataModel", kotlin.jvm.internal.q.a(f1.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(r.class), kotlin.jvm.internal.q.a(v.class), kotlin.jvm.internal.q.a(i.class), kotlin.jvm.internal.q.a(l.class), kotlin.jvm.internal.q.a(u0.class), kotlin.jvm.internal.q.a(e0.class), kotlin.jvm.internal.q.a(h0.class), kotlin.jvm.internal.q.a(k0.class), kotlin.jvm.internal.q.a(x0.class), kotlin.jvm.internal.q.a(a1.class), kotlin.jvm.internal.q.a(d1.class)}, new KSerializer[]{p.f25938a, t.f25953a, g.f25883a, j.f25907a, s0.f25952a, c0.f25857a, f0.f25881a, i0.f25906a, v0.f25976a, y0.f25989a, b1.f25854a}, new Annotation[0]);
            case 22:
                return m1.Companion.serializer();
            case 23:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.model.v2.a.f25991a, 0);
            case 24:
                return m1.Companion.serializer();
            case 25:
                return Icon.Companion.serializer();
            case 26:
                return g2.Companion.serializer();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return x2.Companion.serializer();
            case 28:
                return s4.Companion.serializer();
            default:
                return c3.Companion.serializer();
        }
    }
}
