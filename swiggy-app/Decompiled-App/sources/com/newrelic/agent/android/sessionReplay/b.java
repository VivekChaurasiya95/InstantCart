package com.newrelic.agent.android.sessionReplay;

import java.io.File;
import java.util.function.Predicate;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOCase;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24924a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(String str, int i2) {
        this.f24924a = i2;
        this.b = str;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.f24924a;
        String str = this.b;
        switch (i2) {
            case 0:
                return CrashSessionReplayHandler.lambda$processSessionReplayFiles$0(str, (File) obj);
            case 1:
                return CrashSessionReplayHandler.lambda$cleanupOldSessionReplayFiles$2(str, (File) obj);
            case 2:
                return str.equals((String) obj);
            case 3:
                return IOCase.lambda$forName$0(str, (IOCase) obj);
            default:
                return FilenameUtils.wildcardMatch(str, (String) obj);
        }
    }
}
