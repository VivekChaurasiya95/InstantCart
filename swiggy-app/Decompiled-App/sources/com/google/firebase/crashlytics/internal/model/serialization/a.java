package com.google.firebase.crashlytics.internal.model.serialization;

import android.util.JsonReader;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CrashlyticsReportJsonTransform.ObjectParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23206a;

    public /* synthetic */ a(int i2) {
        this.f23206a = i2;
    }

    @Override // com.google.firebase.crashlytics.internal.model.serialization.CrashlyticsReportJsonTransform.ObjectParser
    public final Object parse(JsonReader jsonReader) {
        switch (this.f23206a) {
            case 0:
                return CrashlyticsReportJsonTransform.parseEventFrame(jsonReader);
            case 1:
                return CrashlyticsReportJsonTransform.parseCustomAttribute(jsonReader);
            case 2:
                return CrashlyticsReportJsonTransform.parseProcessDetails(jsonReader);
            case 3:
                return CrashlyticsReportJsonTransform.parseEvent(jsonReader);
            case 4:
                return CrashlyticsReportJsonTransform.parseEventThread(jsonReader);
            default:
                return CrashlyticsReportJsonTransform.parseEventBinaryImage(jsonReader);
        }
    }
}
