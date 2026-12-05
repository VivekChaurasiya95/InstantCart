package com.google.android.gms.internal.mlkit_vision_text_common;

import com.appsflyer.internal.k;
import com.google.android.gms.internal.ads.a;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzlu implements ObjectEncoder {
    static final zzlu zza = new zzlu();

    static {
        a.D(2, k.D(1, FieldDescriptor.builder("stageId"), LogSubCategory.Context.DEVICE));
    }

    private zzlu() {
    }

    @Override // com.google.firebase.encoders.Encoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        throw null;
    }
}
