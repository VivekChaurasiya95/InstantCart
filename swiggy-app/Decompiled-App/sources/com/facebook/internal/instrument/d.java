package com.facebook.internal.instrument;

import com.newrelic.agent.android.sessionReplay.recovery.SessionReplayOrphanRecoverer;
import java.io.File;
import java.io.FilenameFilter;
import java.util.Arrays;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements FilenameFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16297a;

    public /* synthetic */ d(int i2) {
        this.f16297a = i2;
    }

    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        switch (this.f16297a) {
            case 0:
                str.getClass();
                return androidx.compose.ui.unit.a.C(String.format("^(%s|%s|%s)[0-9]+.json$", Arrays.copyOf(new Object[]{"crash_log_", "shield_log_", "thread_check_log_"}, 3)), str);
            case 1:
                str.getClass();
                return androidx.compose.ui.unit.a.C(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"anr_log_"}, 1)), str);
            case 2:
                str.getClass();
                return androidx.compose.ui.unit.a.C(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"analysis_log_"}, 1)), str);
            case 3:
                str.getClass();
                return new Regex(String.format("^%s[0-9]+.json$", Arrays.copyOf(new Object[]{"error_log_"}, 1))).f(str);
            default:
                return SessionReplayOrphanRecoverer.lambda$recover$0(file, str);
        }
    }
}
