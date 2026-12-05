package com.newrelic.agent.android.stats;

import com.google.firebase.sessions.settings.RemoteSettings;
import com.newrelic.agent.android.Agent;
import com.newrelic.agent.android.ApplicationFramework;
import com.newrelic.agent.android.TaskQueue;
import com.newrelic.agent.android.harvest.DeviceInformation;
import com.newrelic.agent.android.harvest.HarvestAdapter;
import com.newrelic.agent.android.logging.AgentLog;
import com.newrelic.agent.android.logging.AgentLogManager;
import com.newrelic.agent.android.metric.Metric;
import com.newrelic.agent.android.metric.MetricNames;
import in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class StatsEngine extends HarvestAdapter {
    public static final StatsEngine INSTANCE = new StatsEngine();
    public static final StatsEngine SUPPORTABILITY = new SupportabilityDecorator();
    static final AgentLog log = AgentLogManager.getAgentLog();
    public boolean enabled;
    private final ConcurrentHashMap<String, Metric> statsMap;

    public static class SupportabilityDecorator extends StatsEngine {
        public SupportabilityDecorator() {
            super(0);
        }

        public String emptyIfNull(String str) {
            return str == null ? "" : str;
        }

        @Override // com.newrelic.agent.android.stats.StatsEngine
        public Metric lazyGet(String str) {
            DeviceInformation deviceInformation = Agent.getDeviceInformation();
            String strEmptyIfNull = emptyIfNull(null);
            String strEmptyIfNull2 = emptyIfNull(null);
            String strEmptyIfNull3 = emptyIfNull(deviceInformation.getApplicationFrameworkVersion());
            String strEmptyIfNull4 = emptyIfNull(deviceInformation.getAgentVersion());
            if (deviceInformation.getApplicationFramework() != null) {
                ApplicationFramework applicationFramework = deviceInformation.getApplicationFramework();
                Objects.requireNonNull(applicationFramework);
                if (applicationFramework != ApplicationFramework.Native) {
                    strEmptyIfNull = emptyIfNull(deviceInformation.getApplicationFramework().name());
                    if (!strEmptyIfNull3.equals(strEmptyIfNull4)) {
                        strEmptyIfNull2 = emptyIfNull(deviceInformation.getApplicationFrameworkVersion());
                    }
                } else if (!strEmptyIfNull3.isEmpty() && !strEmptyIfNull3.equals(strEmptyIfNull4)) {
                    strEmptyIfNull = emptyIfNull(deviceInformation.getApplicationFramework().name());
                    strEmptyIfNull2 = emptyIfNull(deviceInformation.getApplicationFrameworkVersion());
                }
            }
            String strReplace = str.replace(MetricNames.TAG_FRAMEWORK, emptyIfNull(strEmptyIfNull)).replace(MetricNames.TAG_FRAMEWORK_VERSION, emptyIfNull(strEmptyIfNull2));
            while (strReplace.contains("//")) {
                strReplace = strReplace.replace("//", RemoteSettings.FORWARD_SLASH_STRING);
            }
            return super.lazyGet(strReplace);
        }
    }

    private StatsEngine() {
        this.enabled = true;
        this.statsMap = new ConcurrentHashMap<>();
    }

    public static void calculateMetricsDataUseage() {
        String strReplace = MetricNames.SUPPORTABILITY_DESTINATION_OUTPUT_BYTES.replace(MetricNames.TAG_FRAMEWORK, Agent.getDeviceInformation().getApplicationFramework().name()).replace(MetricNames.TAG_DESTINATION, MetricNames.METRIC_DATA_USAGE_COLLECTOR);
        Iterator<Map.Entry<String, Metric>> it = INSTANCE.getStatsMap().entrySet().iterator();
        long j2 = 0;
        float total = b.DEFAULT_ASPECT_RATIO;
        float exclusive = 0.0f;
        while (it.hasNext()) {
            Metric value = it.next().getValue();
            String name = value.getName();
            if (name.contains("Collector/connect") || name.contains("Collector/data") || name.contains("Collector/f") || name.contains("Collector/mobile_crash")) {
                long count = value.getCount() + j2;
                total = (float) (value.getTotal() + ((double) total));
                exclusive = (float) (value.getExclusive() + ((double) exclusive));
                j2 = count;
            }
        }
        Iterator<Map.Entry<String, Metric>> it2 = SUPPORTABILITY.getStatsMap().entrySet().iterator();
        while (it2.hasNext()) {
            Metric value2 = it2.next().getValue();
            String name2 = value2.getName();
            if (name2.contains("Collector/connect") || name2.contains("Collector/data") || name2.contains("Collector/f") || name2.contains("Collector/mobile_crash")) {
                long count2 = value2.getCount() + j2;
                total = (float) (value2.getTotal() + ((double) total));
                exclusive = (float) (value2.getExclusive() + ((double) exclusive));
                j2 = count2;
            }
        }
        get().inc(strReplace, j2 - 1);
        get().sampleMetricDataUsage(strReplace, total, exclusive);
    }

    public static synchronized void disable() {
        INSTANCE.enabled = false;
        SUPPORTABILITY.enabled = false;
    }

    public static synchronized void enable() {
        INSTANCE.enabled = true;
        SUPPORTABILITY.enabled = true;
    }

    public static StatsEngine get() {
        return INSTANCE;
    }

    public static StatsEngine notice() {
        return SUPPORTABILITY;
    }

    public static void populateMetrics() {
        Iterator<Map.Entry<String, Metric>> it = INSTANCE.getStatsMap().entrySet().iterator();
        while (it.hasNext()) {
            Metric value = it.next().getValue();
            sanitizeSessionStartMetric(value);
            TaskQueue.queue(value);
        }
        Iterator<Map.Entry<String, Metric>> it2 = SUPPORTABILITY.getStatsMap().entrySet().iterator();
        while (it2.hasNext()) {
            TaskQueue.queue(it2.next().getValue());
        }
    }

    public static void reset() {
        INSTANCE.getStatsMap().clear();
        SUPPORTABILITY.getStatsMap().clear();
    }

    private static void sanitizeSessionStartMetric(Metric metric) {
        Double dValueOf = Double.valueOf(1.0d);
        if (metric.getCount() <= 1 || !metric.getName().contains(MetricNames.SESSION_START)) {
            return;
        }
        SUPPORTABILITY.inc(MetricNames.SUPPORTABILITY_SESSION_START_COUNT_VALUE_OVERFLOW);
        metric.setTotal(dValueOf);
        metric.setCount(1L);
        metric.setMin(dValueOf);
        metric.setMax(dValueOf);
        metric.setSumOfSquares(dValueOf);
    }

    public ConcurrentHashMap<String, Metric> getStatsMap() {
        return this.statsMap;
    }

    public void inc(String str) {
        Metric metricLazyGet = lazyGet(str);
        synchronized (metricLazyGet) {
            metricLazyGet.increment();
        }
    }

    public Metric lazyGet(String str) {
        Metric metric = this.statsMap.get(str);
        if (metric == null) {
            metric = new Metric(str);
            if (this.enabled) {
                this.statsMap.put(str, metric);
            }
        }
        return metric;
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvest() {
        calculateMetricsDataUseage();
        populateMetrics();
    }

    @Override // com.newrelic.agent.android.harvest.HarvestLifecycleAware
    public void onHarvestComplete() {
        reset();
    }

    public void sample(String str, float f2) {
        Metric metricLazyGet = lazyGet(str);
        synchronized (metricLazyGet) {
            metricLazyGet.sample(f2);
        }
    }

    public void sampleMetricDataUsage(String str, float f2, float f3) {
        Metric metricLazyGet = lazyGet(str);
        synchronized (metricLazyGet) {
            metricLazyGet.sampleMetricDataUsage(f2, f3);
        }
    }

    public void sampleTimeMs(String str, long j2) {
        float f2 = j2;
        if (f2 >= b.DEFAULT_ASPECT_RATIO && str != null) {
            sample(str, f2 / 1000.0f);
            return;
        }
        log.error("StatsEngine.sampleTimeMs() called with negative time value[" + j2 + "] or missing metric name.");
    }

    public void inc(String str, long j2) {
        Metric metricLazyGet = lazyGet(str);
        synchronized (metricLazyGet) {
            metricLazyGet.increment(j2);
        }
    }

    public /* synthetic */ StatsEngine(int i2) {
        this();
    }
}
