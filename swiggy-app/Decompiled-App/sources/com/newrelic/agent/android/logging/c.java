package com.newrelic.agent.android.logging;

import com.newrelic.com.google.gson.JsonArray;
import java.io.File;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24910a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c(Object obj, int i2) {
        this.f24910a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i2 = this.f24910a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((LogReporter) obj2).lambda$onHarvestComplete$0((File) obj);
                break;
            case 1:
                ((LogReporter) obj2).lambda$rollupLogDataFiles$3((File) obj);
                break;
            case 2:
                ((LogReporter) obj2).lambda$expire$5((File) obj);
                break;
            default:
                LogReporter.lambda$logfileToJsonArray$11((JsonArray) obj2, (String) obj);
                break;
        }
    }
}
