package com.newrelic.agent.android.hybrid;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface JSErrorStore {
    void clear();

    int count();

    void delete(String str);

    List<String> fetchAll();

    Map<String, String> fetchAllEntries();

    boolean store(String str, String str2);
}
