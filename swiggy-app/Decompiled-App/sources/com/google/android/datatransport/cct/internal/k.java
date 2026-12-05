package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f16661a = new k();
    public static final FieldDescriptor b = FieldDescriptor.of("networkType");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16662c = FieldDescriptor.of("mobileSubtype");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        g0 g0Var = (g0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((x) g0Var).f16704a);
        objectEncoderContext2.add(f16662c, ((x) g0Var).b);
    }
}
