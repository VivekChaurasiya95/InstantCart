package com.moengage.pushbase.model;

import android.os.Bundle;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f24756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f24757e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f24758f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f24759g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f24760h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f24761i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f24762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f24763k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final com.moengage.campaigns.core.model.c f24764l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.moengage.campaigns.core.model.c f24765m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, String str2, e eVar, String str3, String str4, long j2, List list, a aVar, Bundle bundle, c cVar, String str5, com.moengage.campaigns.core.model.c cVar2, com.moengage.campaigns.core.model.c cVar3) {
        super(str2, cVar, bundle);
        str4.getClass();
        list.getClass();
        bundle.getClass();
        this.f24756d = str;
        this.f24757e = eVar;
        this.f24758f = str3;
        this.f24759g = str4;
        this.f24760h = j2;
        this.f24761i = list;
        this.f24762j = aVar;
        this.f24763k = str5;
        this.f24764l = cVar2;
        this.f24765m = cVar3;
    }

    public final a e() {
        return this.f24762j;
    }

    public final String toString() {
        return "NotificationPayload(notificationType='" + this.f24756d + "'\n campaignId='" + ((String) this.f24753a) + "'\n text=" + this.f24757e + "\n imageUrl=" + this.f24758f + "\n channelId='" + this.f24759g + "'\n inboxExpiry=" + this.f24760h + "\n actionButtons=" + this.f24761i + "\n kvFeatures=" + this.f24762j + "\n payloadBundle=" + ((Bundle) this.f24754c) + ", campaignAttributes=" + ((c) this.b) + ", animatedImgUrl=" + this.f24763k + "\n imageAccessibilityData=" + this.f24764l + "\n animatedImageAccessibilityData=" + this.f24765m + ')';
    }
}
