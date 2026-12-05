package com.newrelic.agent.android.harvest.type;

import com.newrelic.com.google.gson.JsonPrimitive;

/* JADX INFO: loaded from: classes4.dex */
public class HarvestableLong extends HarvestableValue {
    private long value;

    public HarvestableLong(long j2) {
        this();
        this.value = j2;
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableValue, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonPrimitive asJsonPrimitive() {
        return new JsonPrimitive(Long.valueOf(this.value));
    }

    public HarvestableLong() {
    }
}
