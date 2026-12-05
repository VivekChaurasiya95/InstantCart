package com.newrelic.agent.android.measurement.consumer;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.measurement.MeasurementType;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public class MethodMeasurementConsumer extends MetricMeasurementConsumer {
    private static final String METRIC_PREFIX = "Method/";

    public MethodMeasurementConsumer() {
        super(MeasurementType.Method);
    }

    @Override // com.newrelic.agent.android.measurement.consumer.MetricMeasurementConsumer
    public String formatMetricName(String str) {
        return w.k(METRIC_PREFIX, str.replace(ComposeSessionReplayConstants.Formats.COLOR_HEX_PREFIX, RemoteSettings.FORWARD_SLASH_STRING));
    }
}
