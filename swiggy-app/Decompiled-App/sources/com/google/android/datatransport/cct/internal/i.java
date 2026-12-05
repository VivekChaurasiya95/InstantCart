package com.google.android.datatransport.cct.internal;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f16645a = new i();
    public static final FieldDescriptor b = FieldDescriptor.of("eventTimeMs");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16646c = FieldDescriptor.of("eventCode");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f16647d = FieldDescriptor.of("complianceData");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f16648e = FieldDescriptor.of("eventUptimeMs");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f16649f = FieldDescriptor.of("sourceExtension");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f16650g = FieldDescriptor.of("sourceExtensionJsonProto3");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f16651h = FieldDescriptor.of("timezoneOffsetSeconds");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f16652i = FieldDescriptor.of("networkConnectionInfo");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldDescriptor f16653j = FieldDescriptor.of("experimentIds");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        e0 e0Var = (e0) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((u) e0Var).f16689a);
        u uVar = (u) e0Var;
        objectEncoderContext2.add(f16646c, uVar.b);
        objectEncoderContext2.add(f16647d, uVar.f16690c);
        objectEncoderContext2.add(f16648e, uVar.f16691d);
        objectEncoderContext2.add(f16649f, uVar.f16692e);
        objectEncoderContext2.add(f16650g, uVar.f16693f);
        objectEncoderContext2.add(f16651h, uVar.f16694g);
        objectEncoderContext2.add(f16652i, uVar.f16695h);
        objectEncoderContext2.add(f16653j, uVar.f16696i);
    }
}
