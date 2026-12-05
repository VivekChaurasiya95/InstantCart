package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16641a = new f();
    public static final FieldDescriptor b = FieldDescriptor.of("clearBlob");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16642c = FieldDescriptor.of("encryptedBlob");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        b0 b0Var = (b0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((q) b0Var).f16678a);
        objectEncoderContext2.add(f16642c, ((q) b0Var).b);
    }
}
