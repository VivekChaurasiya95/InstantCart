package com.google.android.gms.internal.mlkit_vision_common;

import com.appsflyer.internal.k;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzeh implements ObjectEncoder {
    static final zzeh zza = new zzeh();
    private static final FieldDescriptor zzb = k.e(1, FieldDescriptor.builder("durationMs"));
    private static final FieldDescriptor zzc = k.e(2, FieldDescriptor.builder(CLConstants.FIELD_ERROR_CODE));
    private static final FieldDescriptor zzd = k.e(3, FieldDescriptor.builder("isColdCall"));
    private static final FieldDescriptor zze = k.e(4, FieldDescriptor.builder("autoManageModelOnBackground"));
    private static final FieldDescriptor zzf = k.e(5, FieldDescriptor.builder("autoManageModelOnLowMemory"));
    private static final FieldDescriptor zzg = k.e(6, FieldDescriptor.builder("isNnApiEnabled"));
    private static final FieldDescriptor zzh = k.e(7, FieldDescriptor.builder("eventsCount"));
    private static final FieldDescriptor zzi = k.e(8, FieldDescriptor.builder("otherErrors"));
    private static final FieldDescriptor zzj = k.e(9, FieldDescriptor.builder("remoteConfigValueForAcceleration"));
    private static final FieldDescriptor zzk = k.e(10, FieldDescriptor.builder("isAccelerated"));

    private zzeh() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
