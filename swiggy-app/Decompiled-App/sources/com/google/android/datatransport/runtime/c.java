package com.google.android.datatransport.runtime;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f16719a = new c();
    public static final FieldDescriptor b = androidx.compose.ui.unit.a.e(1, FieldDescriptor.builder("eventsDroppedCount"));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16720c = androidx.compose.ui.unit.a.e(3, FieldDescriptor.builder(AnalyticsAttribute.APP_EXIT_REASON_ATTRIBUTE));

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        com.google.android.datatransport.runtime.firebase.transport.c cVar = (com.google.android.datatransport.runtime.firebase.transport.c) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, cVar.f16733a);
        objectEncoderContext2.add(f16720c, cVar.b);
    }
}
