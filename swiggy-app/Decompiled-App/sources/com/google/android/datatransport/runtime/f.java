package com.google.android.datatransport.runtime;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class f implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f f16726a = new f();
    public static final FieldDescriptor b = androidx.compose.ui.unit.a.e(1, FieldDescriptor.builder("currentCacheSizeBytes"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16727c = androidx.compose.ui.unit.a.e(2, FieldDescriptor.builder("maxCacheSizeBytes"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        com.google.android.datatransport.runtime.firebase.transport.e eVar = (com.google.android.datatransport.runtime.firebase.transport.e) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, eVar.f16736a);
        objectEncoderContext2.add(f16727c, eVar.b);
    }
}
