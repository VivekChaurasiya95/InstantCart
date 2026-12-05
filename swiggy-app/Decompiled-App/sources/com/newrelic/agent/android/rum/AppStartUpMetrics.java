package com.newrelic.agent.android.rum;

/* JADX INFO: loaded from: classes4.dex */
public class AppStartUpMetrics {
    private Long appOnCreateEndToFirstActivityCreate;
    private Long applicationOnCreateTime;
    private Long coldStartTime;
    private Long firstActivityCreateToResume;
    private Long hotStartTime;

    public AppStartUpMetrics() {
        this.applicationOnCreateTime = 0L;
        this.appOnCreateEndToFirstActivityCreate = 0L;
        this.firstActivityCreateToResume = 0L;
        this.coldStartTime = 0L;
        this.hotStartTime = 0L;
        AppTracer appTracer = AppTracer.getInstance();
        long jLongValue = appTracer.getAppOnCreateEndTime().longValue();
        long jLongValue2 = appTracer.getFirstActivityStartTime().longValue();
        this.applicationOnCreateTime = Long.valueOf(jLongValue > 0 ? jLongValue - appTracer.getAppOnCreateTime().longValue() : 0L);
        this.appOnCreateEndToFirstActivityCreate = Long.valueOf(jLongValue > 0 ? appTracer.getFirstActivityCreatedTime().longValue() - jLongValue : 0L);
        this.firstActivityCreateToResume = Long.valueOf(appTracer.getFirstActivityResumeTime().longValue() - appTracer.getFirstActivityCreatedTime().longValue());
        long jLongValue3 = appTracer.getFirstDrawTime().longValue();
        this.coldStartTime = Long.valueOf(jLongValue3 > 0 ? jLongValue3 - appTracer.getProcessStartTime().longValue() : 0L);
        this.hotStartTime = Long.valueOf(jLongValue2 > 0 ? appTracer.getFirstActivityResumeTime().longValue() - jLongValue2 : 0L);
    }

    public Long getAppOnCreateEndToFirstActivityCreate() {
        return this.appOnCreateEndToFirstActivityCreate;
    }

    public Long getApplicationOnCreateTime() {
        return this.applicationOnCreateTime;
    }

    public Long getColdStartTime() {
        return this.coldStartTime;
    }

    public Long getFirstActivityCreateToResume() {
        return this.firstActivityCreateToResume;
    }

    public Long getHotStartTime() {
        return this.hotStartTime;
    }

    public void setAppOnCreateEndToFirstActivityCreate(Long l2) {
        this.appOnCreateEndToFirstActivityCreate = l2;
    }

    public void setApplicationOnCreateTime(Long l2) {
        this.applicationOnCreateTime = l2;
    }

    public void setColdStartTime(Long l2) {
        this.coldStartTime = l2;
    }

    public void setFirstActivityCreateToResume(Long l2) {
        this.firstActivityCreateToResume = l2;
    }

    public void setHotStartTime(Long l2) {
        this.hotStartTime = l2;
    }

    public String toString() {
        return "NewRelicAppStartUpMetrics{applicationOnCreateTime=" + (this.applicationOnCreateTime.longValue() / 1000.0d) + ", appOnCreateEndToFirstActivityCreate=" + (this.appOnCreateEndToFirstActivityCreate.longValue() / 1000.0d) + ", firstActivityCreateToResume=" + (this.firstActivityCreateToResume.longValue() / 1000.0d) + ", coldStartTime=" + (this.coldStartTime.longValue() / 1000.0d) + ", hotStartTime=" + (this.hotStartTime.longValue() / 1000.0d) + '}';
    }
}
