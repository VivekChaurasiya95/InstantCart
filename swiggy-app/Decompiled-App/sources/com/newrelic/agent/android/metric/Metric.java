package com.newrelic.agent.android.metric;

import androidx.compose.ui.unit.a;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.newrelic.agent.android.harvest.type.HarvestableObject;
import com.newrelic.com.google.gson.JsonElement;
import com.newrelic.com.google.gson.JsonObject;
import com.newrelic.com.google.gson.JsonPrimitive;

/* JADX INFO: loaded from: classes.dex */
public class Metric extends HarvestableObject {
    private long count;
    private Double exclusive;
    private Double max;
    private Double min;
    private String name;
    private String scope;
    private Double sumOfSquares;
    private Double total;

    public Metric(Metric metric) {
        this.name = metric.getName();
        this.scope = metric.getScope();
        this.min = Double.valueOf(metric.getMin());
        this.max = Double.valueOf(metric.getMax());
        this.total = Double.valueOf(metric.getTotal());
        this.sumOfSquares = Double.valueOf(metric.getSumOfSquares());
        this.exclusive = Double.valueOf(metric.getExclusive());
        this.count = metric.getCount();
    }

    public void addExclusive(double d2) {
        Double d3 = this.exclusive;
        if (d3 == null) {
            this.exclusive = Double.valueOf(d2);
        } else {
            this.exclusive = Double.valueOf(d3.doubleValue() + d2);
        }
    }

    public void aggregate(Metric metric) {
        if (metric == null) {
            return;
        }
        increment(metric.getCount());
        if (metric.isCountOnly()) {
            return;
        }
        Double d2 = this.total;
        this.total = Double.valueOf(d2 == null ? metric.getTotal() : d2.doubleValue() + metric.getTotal());
        Double d3 = this.sumOfSquares;
        this.sumOfSquares = Double.valueOf(d3 == null ? metric.getSumOfSquares() : d3.doubleValue() + metric.getSumOfSquares());
        Double d4 = this.exclusive;
        this.exclusive = Double.valueOf(d4 == null ? metric.getExclusive() : d4.doubleValue() + metric.getExclusive());
        setMin(Double.valueOf(metric.getMin()));
        setMax(Double.valueOf(metric.getMax()));
    }

    @Override // com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonElement asJson() {
        return isCountOnly() ? new JsonPrimitive(Long.valueOf(this.count)) : asJsonObject();
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableObject, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonObject asJsonObject() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.add("count", new JsonPrimitive(Long.valueOf(this.count)));
        Double d2 = this.total;
        if (d2 != null) {
            jsonObject.add("total", new JsonPrimitive(d2));
        }
        Double d3 = this.min;
        if (d3 != null) {
            jsonObject.add("min", new JsonPrimitive(d3));
        }
        Double d4 = this.max;
        if (d4 != null) {
            jsonObject.add("max", new JsonPrimitive(d4));
        }
        Double d5 = this.sumOfSquares;
        if (d5 != null) {
            jsonObject.add("sum_of_squares", new JsonPrimitive(d5));
        }
        Double d6 = this.exclusive;
        if (d6 != null) {
            jsonObject.add("exclusive", new JsonPrimitive(d6));
        }
        return jsonObject;
    }

    public void clear() {
        this.min = null;
        this.max = null;
        this.total = null;
        this.sumOfSquares = null;
        this.exclusive = null;
        this.count = 0L;
    }

    public long getCount() {
        return this.count;
    }

    public double getExclusive() {
        Double d2 = this.exclusive;
        return (d2 == null || d2.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.exclusive.doubleValue();
    }

    public double getMax() {
        Double d2 = this.max;
        return (d2 == null || d2.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.max.doubleValue();
    }

    public double getMin() {
        Double d2 = this.min;
        return (d2 == null || d2.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.min.doubleValue();
    }

    public String getName() {
        return this.name;
    }

    public String getScope() {
        return this.scope;
    }

    public String getStringScope() {
        String str = this.scope;
        return str == null ? "" : str;
    }

    public double getSumOfSquares() {
        Double d2 = this.sumOfSquares;
        return (d2 == null || d2.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.sumOfSquares.doubleValue();
    }

    public double getTotal() {
        Double d2 = this.total;
        return (d2 == null || d2.doubleValue() < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : this.total.doubleValue();
    }

    public void increment(long j2) {
        this.count += j2;
    }

    public boolean isCountOnly() {
        return this.total == null;
    }

    public boolean isScoped() {
        return this.scope != null;
    }

    public boolean isUnscoped() {
        return this.scope == null;
    }

    public void sample(double d2) {
        this.count++;
        Double d3 = this.total;
        if (d3 == null) {
            this.total = Double.valueOf(d2);
            this.sumOfSquares = Double.valueOf(d2 * d2);
        } else {
            this.total = Double.valueOf(d3.doubleValue() + d2);
            this.sumOfSquares = Double.valueOf((d2 * d2) + this.sumOfSquares.doubleValue());
        }
        setMin(Double.valueOf(d2));
        setMax(Double.valueOf(d2));
    }

    public void sampleMetricDataUsage(double d2, double d3) {
        Double dValueOf = Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE);
        this.count++;
        Double d4 = this.total;
        if (d4 == null) {
            this.total = Double.valueOf(d2);
        } else {
            this.total = Double.valueOf(d4.doubleValue() + d2);
        }
        Double d5 = this.exclusive;
        if (d5 == null) {
            this.exclusive = Double.valueOf(d3);
        } else {
            this.exclusive = Double.valueOf(d5.doubleValue() + d3);
        }
        this.sumOfSquares = dValueOf;
        this.min = dValueOf;
        this.max = dValueOf;
    }

    public void setCount(long j2) {
        this.count = j2;
    }

    public void setExclusive(Double d2) {
        this.exclusive = d2;
    }

    public void setMax(Double d2) {
        if (d2 == null) {
            return;
        }
        if (this.max == null) {
            this.max = d2;
        } else if (d2.doubleValue() > this.max.doubleValue()) {
            this.max = d2;
        }
    }

    public void setMaxFieldValue(Double d2) {
        this.max = d2;
    }

    public void setMin(Double d2) {
        if (d2 == null) {
            return;
        }
        if (this.min == null) {
            this.min = d2;
        } else if (d2.doubleValue() < this.min.doubleValue()) {
            this.min = d2;
        }
    }

    public void setMinFieldValue(Double d2) {
        this.min = d2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setScope(String str) {
        this.scope = str;
    }

    public void setSumOfSquares(Double d2) {
        this.sumOfSquares = d2;
    }

    public void setTotal(Double d2) {
        this.total = d2;
    }

    public String toString() {
        long j2 = this.count;
        Double d2 = this.total;
        Double d3 = this.max;
        Double d4 = this.min;
        String str = this.scope;
        String str2 = this.name;
        Double d5 = this.exclusive;
        Double d6 = this.sumOfSquares;
        StringBuilder sb = new StringBuilder("Metric{count=");
        sb.append(j2);
        sb.append(", total=");
        sb.append(d2);
        sb.append(", max=");
        sb.append(d3);
        sb.append(", min=");
        sb.append(d4);
        a.z(sb, ", scope='", str, "', name='", str2);
        sb.append("', exclusive='");
        sb.append(d5);
        sb.append("', sumofsquares='");
        sb.append(d6);
        sb.append("'}");
        return sb.toString();
    }

    public void increment() {
        increment(1L);
    }

    public Metric(String str, String str2) {
        this.name = str;
        this.scope = str2;
        this.count = 0L;
    }

    public Metric(String str) {
        this(str, null);
    }
}
