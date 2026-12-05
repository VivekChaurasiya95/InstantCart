package com.newrelic.agent.android.measurement.producer;

import com.newrelic.agent.android.measurement.HttpTransactionMeasurement;
import com.newrelic.agent.android.measurement.Measurement;
import com.newrelic.agent.android.measurement.MeasurementType;
import com.newrelic.agent.android.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class NetworkMeasurementProducer extends BaseMeasurementProducer {
    public NetworkMeasurementProducer() {
        super(MeasurementType.Network);
    }

    public void produceMeasurement(String str, String str2, int i2, int i3, long j2, double d2, long j3, long j4, String str3) {
        String strSanitizeUrl = Util.sanitizeUrl(str);
        if (strSanitizeUrl == null) {
            return;
        }
        produceMeasurement(new HttpTransactionMeasurement(strSanitizeUrl, str2, i2, i3, j2, d2, j3, j4, str3));
    }

    public void produceMeasurement(HttpTransactionMeasurement httpTransactionMeasurement) {
        String strSanitizeUrl = Util.sanitizeUrl(httpTransactionMeasurement.getUrl());
        if (strSanitizeUrl != null) {
            httpTransactionMeasurement.setUrl(strSanitizeUrl);
            super.produceMeasurement((Measurement) httpTransactionMeasurement);
        }
    }
}
