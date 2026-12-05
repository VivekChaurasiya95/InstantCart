package com.moengage.pushbase.model;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f24723a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f24726e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f24727f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f24728g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f24729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f24730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f24731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f24732k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f24733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moengage.campaigns.core.model.c f24734m;

    public a(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, long j2, boolean z6, String str2, boolean z7, String str3, String str4, com.moengage.campaigns.core.model.c cVar) {
        str.getClass();
        str2.getClass();
        this.f24723a = str;
        this.b = z;
        this.f24724c = z2;
        this.f24725d = z3;
        this.f24726e = z4;
        this.f24727f = z5;
        this.f24728g = j2;
        this.f24729h = z6;
        this.f24730i = str2;
        this.f24731j = z7;
        this.f24732k = str3;
        this.f24733l = str4;
        this.f24734m = cVar;
    }

    public final boolean a() {
        return this.f24725d;
    }

    public final String toString() {
        return "AddOnFeatures(campaignTag='" + this.f24723a + "', shouldIgnoreInbox=" + this.b + ", pushToInbox=" + this.f24724c + ", isRichPush=" + this.f24725d + ", isPersistent=" + this.f24726e + ", shouldDismissOnClick=" + this.f24727f + ", autoDismissTime=" + this.f24728g + ", shouldShowMultipleNotification=" + this.f24729h + ", largeIconUrl='" + this.f24730i + "', hasHtmlContent=" + this.f24731j + ", groupKey=" + this.f24732k + ", notificationId: " + this.f24733l + ", stickyNotificationAccessibilityData: " + this.f24734m + "))";
    }
}
