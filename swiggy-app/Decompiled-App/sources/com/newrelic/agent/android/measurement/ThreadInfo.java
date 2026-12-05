package com.newrelic.agent.android.measurement;

/* JADX INFO: loaded from: classes4.dex */
public class ThreadInfo {
    private long id;
    private String name;

    public ThreadInfo(Thread thread) {
        this(thread.getId(), thread.getName());
    }

    public static ThreadInfo fromThread(Thread thread) {
        return new ThreadInfo(thread);
    }

    public long getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public void setId(long j2) {
        this.id = j2;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return "ThreadInfo{id=" + this.id + ", name='" + this.name + "'}";
    }

    public ThreadInfo(long j2, String str) {
        this.id = j2;
        this.name = str;
    }

    public ThreadInfo() {
        this(Thread.currentThread());
    }
}
