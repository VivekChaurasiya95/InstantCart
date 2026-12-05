package com.google.android.datatransport.runtime;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16705a = new a();
    public static final FieldDescriptor b = androidx.compose.ui.unit.a.e(1, FieldDescriptor.builder("window"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16706c = androidx.compose.ui.unit.a.e(2, FieldDescriptor.builder("logSourceMetrics"));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f16707d = androidx.compose.ui.unit.a.e(3, FieldDescriptor.builder("globalMetrics"));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f16708e = androidx.compose.ui.unit.a.e(4, FieldDescriptor.builder("appNamespace"));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        com.google.android.datatransport.runtime.firebase.transport.a aVar = (com.google.android.datatransport.runtime.firebase.transport.a) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, aVar.f16729a);
        objectEncoderContext2.add(f16706c, aVar.b);
        objectEncoderContext2.add(f16707d, aVar.f16730c);
        objectEncoderContext2.add(f16708e, aVar.f16731d);
    }
}
