package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f16637a = new d();
    public static final FieldDescriptor b = FieldDescriptor.of("clientType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16638c = FieldDescriptor.of("androidClientInfo");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        z zVar = (z) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((o) zVar).f16676a);
        objectEncoderContext2.add(f16638c, ((o) zVar).b);
    }
}
