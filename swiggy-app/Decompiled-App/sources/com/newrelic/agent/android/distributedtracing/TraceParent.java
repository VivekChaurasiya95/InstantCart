package com.newrelic.agent.android.distributedtracing;

import androidx.camera.camera2.internal.l;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class TraceParent implements TraceHeader {
    public static final String TRACE_PARENT_HEADER = "traceparent";
    static final String TRACE_PARENT_HEADER_FMT = "%s-%s-%s-%s";
    static final int TRACE_PARENT_VERSION = 0;
    final String parentId = DistributedTracing.generateSpanId();
    final TraceContext traceContext;

    public static class W3CTraceParent extends TraceParent {
        static final String TRACE_PARENT_HEADER_REGEX = "^(\\d+)-([A-Fa-f0-9]{32})-([A-Fa-f0-9]{16})?-(\\d+)$";

        public W3CTraceParent(TraceContext traceContext) {
            super(traceContext);
        }

        @Override // com.newrelic.agent.android.distributedtracing.TraceHeader
        public String getHeaderValue() {
            Locale locale = Locale.ROOT;
            String version = getVersion();
            TraceContext traceContext = this.traceContext;
            String str = traceContext.traceId;
            String str2 = this.parentId;
            String sampled = traceContext.getSampled();
            StringBuilder sb = new StringBuilder();
            sb.append(version);
            sb.append("-");
            sb.append(str);
            sb.append("-");
            sb.append(str2);
            return l.v(sb, "-", sampled);
        }
    }

    public TraceParent(TraceContext traceContext) {
        this.traceContext = traceContext;
    }

    public static TraceParent createTraceParent(TraceContext traceContext) {
        return new W3CTraceParent(traceContext);
    }

    @Override // com.newrelic.agent.android.distributedtracing.TraceHeader
    public String getHeaderName() {
        return TRACE_PARENT_HEADER;
    }

    public String getParentId() {
        return this.parentId;
    }

    public String getVersion() {
        return String.format(Locale.ROOT, "%02x", 0);
    }
}
