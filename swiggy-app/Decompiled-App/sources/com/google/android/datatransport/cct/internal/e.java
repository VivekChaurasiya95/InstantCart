package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class e implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f16639a = new e();
    public static final FieldDescriptor b = FieldDescriptor.of("privacyContext");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16640c = FieldDescriptor.of("productIdOrigin");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        a0 a0Var = (a0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((p) a0Var).f16677a);
        objectEncoderContext2.add(f16640c, ((p) a0Var).b);
    }
}
