package com.moengage.pushbase.internal.repository;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f24716a = p0.e(new Pair("m_nav", "navigate"), new Pair("m_track", "track"), new Pair("m_share", FirebaseAnalytics.Event.SHARE), new Pair("m_call", "call"), new Pair("m_copy", "copy"), new Pair("m_set", "track"), new Pair("m_remind_exact", "snooze"), new Pair("m_remind_inexact", "remindLater"), new Pair("m_custom", ComposeSessionReplayConstants.Modes.CUSTOM));
}
