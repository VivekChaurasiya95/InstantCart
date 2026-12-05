package com.newrelic.agent.android.analytics;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SessionEvent extends AnalyticsEvent {
    public SessionEvent(Set<AnalyticsAttribute> set) {
        super(null, AnalyticsEventCategory.Session, "Mobile", set);
    }

    public SessionEvent() {
        super(null, AnalyticsEventCategory.Session);
    }
}
