package com.newrelic.agent.android.measurement;

import com.newrelic.agent.android.metric.Metric;

/* JADX INFO: loaded from: classes4.dex */
public class CustomMetricMeasurement extends CategorizedMeasurement {
    private Metric customMetric;

    public CustomMetricMeasurement(String str, int i2, double d2, double d3) {
        this();
        setName(str);
        Metric metric = new Metric(str);
        this.customMetric = metric;
        metric.setCount(i2);
        this.customMetric.setTotal(Double.valueOf(d2));
        this.customMetric.setSumOfSquares(Double.valueOf(d2 * d2));
        this.customMetric.setMin(Double.valueOf(d2));
        this.customMetric.setMax(Double.valueOf(d2));
        this.customMetric.setExclusive(Double.valueOf(d3));
    }

    public Metric getCustomMetric() {
        return this.customMetric;
    }

    public CustomMetricMeasurement() {
        super(MeasurementType.Custom);
    }
}
