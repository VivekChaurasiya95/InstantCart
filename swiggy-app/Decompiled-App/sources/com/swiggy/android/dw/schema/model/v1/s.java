package com.swiggy.android.dw.schema.model.v1;

import com.google.mlkit.genai.common.GenAiException;
import com.swiggy.android.dw.schema.properties.i4;
import com.swiggy.android.dw.schema.properties.k8;
import com.swiggy.android.dw.schema.properties.s4;
import com.swiggy.android.dw.schema.properties.u7;
import com.swiggy.android.dw.schema.properties.x2;
import com.swiggy.android.dw.schema.properties.x3;
import java.lang.annotation.Annotation;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.z1;
import org.bouncycastle.crypto.params.Argon2Parameters;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25951a;

    public /* synthetic */ s(int i2) {
        this.f25951a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f25951a) {
            case 0:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 1:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 2:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 3:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 4:
                return x2.Companion.serializer();
            case 5:
                return s4.Companion.serializer();
            case 6:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v1.LayoutChild", kotlin.jvm.internal.q.a(x.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(c.class), kotlin.jvm.internal.q.a(n0.class)}, new KSerializer[]{a.f25842a, l0.f25930a}, new Annotation[0]);
            case 7:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v1.LayoutChildrenProperties", kotlin.jvm.internal.q.a(z.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(f.class), kotlin.jvm.internal.q.a(q0.class)}, new KSerializer[]{d.f25858a, o0.f25937a}, new Annotation[0]);
            case 8:
                return new kotlinx.serialization.f("com.swiggy.android.dw.schema.model.v1.LayoutDataModel", kotlin.jvm.internal.q.a(b0.class), new kotlin.reflect.c[]{kotlin.jvm.internal.q.a(i.class), kotlin.jvm.internal.q.a(l.class), kotlin.jvm.internal.q.a(u0.class)}, new KSerializer[]{g.f25883a, j.f25907a, s0.f25952a}, new Annotation[0]);
            case 9:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 10:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 11:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 12:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 13:
                return x3.Companion.serializer();
            case 14:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 15:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 16:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 17:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 18:
                return s4.Companion.serializer();
            case Argon2Parameters.ARGON2_VERSION_13 /* 19 */:
                return i4.Companion.serializer();
            case 20:
                return s4.Companion.serializer();
            case 21:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case 22:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 23:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
            case 24:
                return new kotlinx.serialization.internal.e(k8.Companion.serializer(), 0);
            case 25:
                return f1.Companion.serializer();
            case 26:
                return com.swiggy.android.dw.schema.properties.b0.Companion.serializer();
            case GenAiException.ErrorCode.PER_APP_BATTERY_USE_QUOTA_EXCEEDED /* 27 */:
                return new kotlinx.serialization.internal.e(com.swiggy.android.dw.schema.properties.c0.f26141a, 0);
            case 28:
                return new kotlinx.serialization.internal.e(l0.f25930a, 0);
            default:
                return new kotlinx.serialization.internal.r0(z1.f88597a, u7.Companion.serializer());
        }
    }
}
