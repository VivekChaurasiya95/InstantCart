package com.google.android.datatransport.cct.internal;

import com.appsflyer.AdRevenueScheme;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.newrelic.agent.android.analytics.AnalyticsAttribute;
import in.juspay.hyper.constants.LogSubCategory;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ObjectEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f16624a = new b();
    public static final FieldDescriptor b = FieldDescriptor.of("sdkVersion");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final FieldDescriptor f16625c = FieldDescriptor.of("model");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final FieldDescriptor f16626d = FieldDescriptor.of("hardware");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final FieldDescriptor f16627e = FieldDescriptor.of(LogSubCategory.Context.DEVICE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FieldDescriptor f16628f = FieldDescriptor.of("product");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FieldDescriptor f16629g = FieldDescriptor.of(AnalyticsAttribute.OS_BUILD_ATTRIBUTE);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FieldDescriptor f16630h = FieldDescriptor.of("manufacturer");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FieldDescriptor f16631i = FieldDescriptor.of(AnalyticsAttribute.APP_EXIT_FINGERPRINT_ATTRIBUTE);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FieldDescriptor f16632j = FieldDescriptor.of("locale");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final FieldDescriptor f16633k = FieldDescriptor.of(AdRevenueScheme.COUNTRY);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final FieldDescriptor f16634l = FieldDescriptor.of("mccMnc");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final FieldDescriptor f16635m = FieldDescriptor.of("applicationBuild");

    @Override // com.google.firebase.encoders.Encoder
    public final void encode(Object obj, ObjectEncoderContext objectEncoderContext) throws IOException {
        a aVar = (a) obj;
        ObjectEncoderContext objectEncoderContext2 = objectEncoderContext;
        objectEncoderContext2.add(b, ((m) aVar).f16664a);
        m mVar = (m) aVar;
        objectEncoderContext2.add(f16625c, mVar.b);
        objectEncoderContext2.add(f16626d, mVar.f16665c);
        objectEncoderContext2.add(f16627e, mVar.f16666d);
        objectEncoderContext2.add(f16628f, mVar.f16667e);
        objectEncoderContext2.add(f16629g, mVar.f16668f);
        objectEncoderContext2.add(f16630h, mVar.f16669g);
        objectEncoderContext2.add(f16631i, mVar.f16670h);
        objectEncoderContext2.add(f16632j, mVar.f16671i);
        objectEncoderContext2.add(f16633k, mVar.f16672j);
        objectEncoderContext2.add(f16634l, mVar.f16673k);
        objectEncoderContext2.add(f16635m, mVar.f16674l);
    }
}
