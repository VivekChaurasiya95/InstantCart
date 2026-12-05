package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f16654a = new j();
    public static final FieldDescriptor b = FieldDescriptor.of("requestTimeMs");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16655c = FieldDescriptor.of("requestUptimeMs");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f16656d = FieldDescriptor.of("clientInfo");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f16657e = FieldDescriptor.of("logSource");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f16658f = FieldDescriptor.of("logSourceName");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f16659g = FieldDescriptor.of("logEvent");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f16660h = FieldDescriptor.of("qosTier");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        f0 f0Var = (f0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((v) f0Var).f16697a);
        v vVar = (v) f0Var;
        objectEncoderContext2.add(f16655c, vVar.b);
        objectEncoderContext2.add(f16656d, vVar.f16698c);
        objectEncoderContext2.add(f16657e, vVar.f16699d);
        objectEncoderContext2.add(f16658f, vVar.f16700e);
        objectEncoderContext2.add(f16659g, vVar.f16701f);
        objectEncoderContext2.add(f16660h, vVar.f16702g);
    }
}
