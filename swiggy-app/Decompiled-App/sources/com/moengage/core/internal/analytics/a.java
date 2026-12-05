package com.moengage.core.internal.analytics;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f23986a = a0.j("utm_source", "source");
    public static final List b = a0.j("utm_campaign", "campaign");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f23987c = a0.j("utm_medium", "medium");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f23988d = a0.j("utm_id", "id");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final List f23989e = a0.j("utm_content", FirebaseAnalytics.Param.CONTENT);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final List f23990f = a0.j("utm_term", FirebaseAnalytics.Param.TERM);
}
