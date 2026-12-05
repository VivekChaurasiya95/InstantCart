package com.newrelic.agent.android.harvest;

import com.newrelic.agent.android.harvest.type.HarvestableArray;
import com.newrelic.com.google.gson.JsonArray;
import com.newrelic.com.google.gson.JsonPrimitive;
import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public class DataToken extends HarvestableArray {
    private int accountId;
    private int agentId;

    public DataToken(int i2, int i3) {
        this.accountId = i2;
        this.agentId = i3;
    }

    public static DataToken newFromJson(JsonArray jsonArray) {
        DataToken dataToken = new DataToken();
        dataToken.setAccountId(jsonArray.get(0).getAsInt());
        dataToken.setAgentId(jsonArray.get(1).getAsInt());
        return dataToken;
    }

    public int[] asIntArray() {
        return new int[]{this.accountId, this.agentId};
    }

    @Override // com.newrelic.agent.android.harvest.type.HarvestableArray, com.newrelic.agent.android.harvest.type.BaseHarvestable, com.newrelic.agent.android.harvest.type.Harvestable
    public JsonArray asJsonArray() {
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(new JsonPrimitive(Integer.valueOf(this.accountId)));
        jsonArray.add(new JsonPrimitive(Integer.valueOf(this.agentId)));
        return jsonArray;
    }

    public void clear() {
        this.accountId = 0;
        this.agentId = 0;
    }

    public int getAccountId() {
        return this.accountId;
    }

    public int getAgentId() {
        return this.agentId;
    }

    public boolean isValid() {
        return this.accountId > 0 && this.agentId > 0;
    }

    public void setAccountId(int i2) {
        this.accountId = i2;
    }

    public void setAgentId(int i2) {
        this.agentId = i2;
    }

    public String toString() {
        return w.l("DataToken{accountId=", ", agentId=", this.accountId, this.agentId, "}");
    }

    public DataToken() {
        clear();
    }
}
